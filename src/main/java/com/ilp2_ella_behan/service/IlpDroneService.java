package com.ilp2_ella_behan.service;

import com.ilp2_ella_behan.data.type.Drone;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class IlpDroneService {
    private final RestTemplate restTemplate;
    private final String ilpEndpoint;

    @Autowired
    public IlpDroneService(RestTemplate restTemplate,@Qualifier("ilpEndpoint") String ilpEndpoint) {
        this.restTemplate = restTemplate;
        this.ilpEndpoint = ilpEndpoint;
    }

    public List<Drone> getAllDrones(){
        String url = ilpEndpoint + "/drones";
        Drone[] response = restTemplate.getForObject(url, Drone[].class);
        if (response == null){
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
}
