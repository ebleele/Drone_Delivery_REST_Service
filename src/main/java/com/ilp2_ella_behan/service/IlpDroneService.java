package com.ilp2_ella_behan.service;

import com.ilp2_ella_behan.data.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.print.attribute.Attribute;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class IlpDroneService {
    private final RestTemplate restTemplate;
    private final String ilpEndpoint;

    @Autowired
    public IlpDroneService(RestTemplate restTemplate, @Qualifier("ilpEndpoint") String ilpEndpoint) {
        this.restTemplate = restTemplate;
        this.ilpEndpoint = ilpEndpoint;
    }

    public List<Drone> getAllDrones() {
        String url = ilpEndpoint + "/drones";
        Drone[] response = restTemplate.getForObject(url, Drone[].class);
        if (response == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(response);
    }

    public List<String> getDroneIdsWithCooling(boolean cooling) {
        return getAllDrones().stream()
                .filter(d -> d.getCapability() != null && d.getCapability().getCooling() == cooling)
                .map(Drone::getId).collect(Collectors.toList());
    }

    public Optional<Drone> getDroneById(String id) {
        List<Drone> drones = getAllDrones();
        return drones.stream()
                .filter(d -> id.equals(d.getId()))
                .findFirst();
    }

    public List<String> queryAsPath(String attributeName, String attributeValue) {
        String url = ilpEndpoint + "/drones";

        List<Map<String, Object>> drones =
                restTemplate.getForObject(url, List.class);
        if (drones == null) {
            return Collections.emptyList();
        }
         return drones.stream()
                 .filter(d-> droneMatchesAttribute(d, attributeName, attributeValue))
                 .map(d-> String.valueOf(d.get("id")))
                 .collect(Collectors.toList());
    }

    public List<String> query(List<QueryAttribute> queries) {
        String url = ilpEndpoint + "/drones";

        List<Map<String, Object>> drones =
                restTemplate.getForObject(url, List.class);

        if (drones == null || queries == null || queries.isEmpty()) {
            return Collections.emptyList();
        }

        return drones.stream()
                .filter(d-> droneMatchesAllAttributes(d, queries))
                .map(d-> String.valueOf(d.get("id")))
                .collect(Collectors.toList());
    }

    private boolean droneMatchesAllAttributes(Map<String, Object> drone, List<QueryAttribute> queries) {
        for (QueryAttribute q : queries) {
            if(!droneMatchesSingle(drone, q)) {
                return false;
            }
        }
        return true;
    }

    private Object findAttributeValue(Map<String, Object> drone, String attributeName) {
        Object raw = drone.get(attributeName);

        if (raw == null) {
            Object capsObj = drone.get("capability");
            if (capsObj instanceof Map) {
                Map<String, Object> caps = (Map<String, Object>) capsObj;
                raw = caps.get(attributeName);
            }
        }
        return raw;
    }

    private boolean droneMatchesSingle(Map<String, Object> drone, QueryAttribute q) {
        String attributeName = q.getAttribute();
        String op = q.getOperator();
        String valueStr = q.getValue();

        Object raw = findAttributeValue(drone, attributeName);
        if (raw == null) {
            return false;
        }

        if (raw instanceof Number) {
            double actual = ((Number) raw).doubleValue();
            double expected;
            try {
                expected = Double.parseDouble(valueStr);
            } catch (NumberFormatException e) {
                return false;
            }

            return switch (op) {
                case "=" -> Double.compare(actual, expected) == 0;
                case "!=" -> Double.compare(actual, expected) != 0;
                case "<" -> actual < expected;
                case ">" -> actual > expected;
                default -> false;
            };
        }
        if (raw instanceof Boolean){
            boolean actual = (Boolean) raw;
            boolean expected = Boolean.parseBoolean(valueStr);
            return switch (op) {
                case "=" -> actual == expected;
                case "!=" -> actual != expected;
                default -> false;
            };
        }

        String actualStr = raw.toString();
        return switch (op) {
            case "=" -> actualStr.equals(valueStr);
            case "!=" -> !actualStr.equals(valueStr);
            default -> false;
        };

    }


    private boolean droneMatchesAttribute(Map<String, Object> drone,
                                          String attributeName,
                                          String attributeValue) {
        Object raw = drone.get(attributeName);
        System.out.println("root '" + attributeName + "' = " + raw);

        if (raw == null) {
            Object capsObj = drone.get("capability");
            if (capsObj instanceof Map) {
                Map<String, Object> caps = (Map<String, Object>) capsObj;
                raw = caps.get(attributeName);
                System.out.println("capability'" + attributeName + "'=" + raw);
            }
        }

        if (raw == null) {
            return false;
        }

        if (raw instanceof Number) {
            try {
                double expected = Double.parseDouble(attributeValue);
                double actual = ((Number) raw).doubleValue();
                return Double.compare(actual, expected) == 0;
            } catch (NumberFormatException e) {
                return false;
            }
        }

        if (raw instanceof Boolean) {
            boolean expected = Boolean.parseBoolean(attributeValue);
            return ((Boolean) raw) == expected;
        }

        return raw.toString().equals(attributeValue);


    }

    public Map<String, List<Availability>> getAvailabilityByDroneId() {

        String url = ilpEndpoint + "/drone-for-service-point";

        DroneForServicePoint[] response =
                restTemplate.getForObject(url, DroneForServicePoint[].class);

        Map<String, List<Availability>> map = new HashMap<>();

        for (DroneForServicePoint sp : response) {
            for (DroneAvailabilityItem item : sp.getDrones()) {
                map.put(item.getId(), item.getAvailability());
            }
        }

        return map;
    }

    public List<String> queryAvailableDrones(List<MedDispatchRec> request) {
        return getAvailableDronesCombined(request);
    }

    public List<String> getAvailableDronesCapability(List<MedDispatchRec> request) {
        String url = ilpEndpoint + "/drones";
        List<Map<String, Object>> drones =
                restTemplate.getForObject(url, List.class);
        if (drones == null) {
            return Collections.emptyList();
        }

        return drones.stream()
                .filter(d -> {
                    Map<String, Object> capability =
                            (Map<String, Object>) d.get("capability");
                    if (capability == null) {
                        return false;
                    }

                    boolean droneCooling =
                            Boolean.TRUE.equals(capability.get("cooling"));
                    boolean droneHeating =
                            Boolean.TRUE.equals(capability.get("heating"));
                    double droneCapacity =
                            ((Number) capability.get("capacity")).doubleValue();
                    double droneCost =
                            ((Number) capability.get("costInitial")).doubleValue()
                                    + ((Number) capability.get("costFinal")).doubleValue()
                                    + (((Number) capability.get("costPerMove")).doubleValue()
                                    * ((Number) capability.get("maxMoves")).doubleValue());

                    for (MedDispatchRec reqRecord : request) {
                        Requirements req = reqRecord.getRequirements();
                        boolean capacityMatches = droneCapacity >= req.getCapacity();
                        boolean heatingMatches =
                                (req.getHeating() == null || !req.getHeating()) || droneHeating;
                        boolean coolingMatches =
                                (req.getCooling() == null || !req.getCooling()) || droneCooling;
                        boolean costMatches =
                                (req.getMaxCost() == null || req.getMaxCost() == 0.0)
                                        || droneCost <= req.getMaxCost();

                        if (!(capacityMatches && heatingMatches && coolingMatches && costMatches)) {
                            return false;
                        }
                    }
                    return true;
                })
                .map(d -> (String) d.get("id")).collect(Collectors.toList());
    }

    public List<String> getAvailableDronesDateTime(List<MedDispatchRec> request) {
        String url = ilpEndpoint + "/drones-for-service-points";

        DroneForServicePoint[] servicePoints = restTemplate.getForObject(url, DroneForServicePoint[].class);

        List<DroneAvailabilityItem> allDrones = Arrays.stream(servicePoints)
                .flatMap(sp -> sp.getDrones().stream())
                .toList();

        return allDrones.stream()
                .filter(drone ->
                        request.stream()
                                .allMatch(req -> isDroneAvailableForDispatch(drone, req)))
                .map(DroneAvailabilityItem::getId)
                .distinct()
                .collect(Collectors.toList());
    }

    private boolean isDroneAvailableForDispatch(DroneAvailabilityItem drone, MedDispatchRec rec) {
        List<Availability> availability = drone.getAvailability();

        LocalDate date = rec.getDate();
        LocalTime time = rec.getTime();

        return availability.stream().anyMatch(window -> {

            String droneDay = window.getDayOfWeek();
            LocalTime droneFrom = window.getFrom();
            LocalTime droneUntil = window.getUntil();

            if (date == null && time != null) {
                return !time.isBefore(droneFrom) && !time.isAfter(droneUntil);
            }
            if (date != null && time == null) {
                return droneDay.equalsIgnoreCase(date.getDayOfWeek().toString());
            }
            if (date == null && time == null) {
                return true;
            }

            // Case 4: Both provided
            return droneDay.equalsIgnoreCase(date.getDayOfWeek().toString())
                    && !time.isBefore(droneFrom)
                    && !time.isAfter(droneUntil);
        });
    }

    public List<String> getAvailableDronesCombined(List<MedDispatchRec> request) {
        List<String> capabilityDrones = getAvailableDronesCapability(request);
        List<String> dateTimeDrones = getAvailableDronesDateTime(request);

        capabilityDrones.retainAll(dateTimeDrones);

        return capabilityDrones;

    }
}
