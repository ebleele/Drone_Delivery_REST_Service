package com.ilp2_ella_behan.data.type;

import java.util.List;

public class DroneForServicePoint {
    private int servicePointId;
    private List<DronesAvailability> drones;

    public DroneForServicePoint(){}
    public DroneForServicePoint(int servicePointId, List<DronesAvailability> drones){
        this.servicePointId = servicePointId;
        this.drones = drones;
    }

    public int getServicePointId(){
        return servicePointId;
    }
    private void setServicePointId(int servicePointId) {
        this.servicePointId = servicePointId;
    }
    public List<DronesAvailability> getDrones(){
        return drones;
    }
    private void setDayOfWeek(List<DronesAvailability> drones) {
        this.drones = drones;
    }
}
