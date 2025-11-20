package com.ilp2_ella_behan.data.type;

public class DroneServicePoint {
    public String name;
    public Integer id;
    public LngLatAlt location;

    public DroneServicePoint(){}
    public DroneServicePoint(String name, Integer id, LngLatAlt location){
        this.name = name;
        this.id = id;
        this.location = location;
    }

    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getId(){
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public LngLatAlt getLocation(){
        return location;
    }
    public void setLocation(LngLatAlt location) {
        this.location = location;
    }
}
