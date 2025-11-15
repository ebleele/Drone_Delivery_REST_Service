package com.ilp2_ella_behan.data.type;

public class Drone {
    private String name;
    private String id;
    private DroneCapability capability;

    public Drone() {}

    public Drone(String name, String id, DroneCapability capability) {
        this.name = name;
        this.id = id;
        this.capability = capability;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public DroneCapability getCapability() {
        return capability;
    }
    public void setCapability(DroneCapability capability) {
        this.capability = capability;
    }


}
