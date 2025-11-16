package com.ilp2_ella_behan.data.type;

public class DroneServicePoint {
    private String name;
    private int id;
    private LngLatAlt location;

    public DroneServicePoint(){}
    public DroneServicePoint(String name, int id, LngLatAlt location){
        this.name = name;
        this.id = id;
        this.location = location;
    }

    public String getName(){
        return name;
    }
    private void setName(String name) {
        this.name = name;
    }
    public int getId(){
        return id;
    }
    private void setId(int id) {
        this.id = id;
    }
    public LngLatAlt getLocation(){
        return location;
    }
    private void setLocation(LngLatAlt location) {
        this.location = location;
    }
}
