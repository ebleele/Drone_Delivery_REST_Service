package com.ilp2_ella_behan.data;

public class ServicePoint {
    public String name;
    public Integer id;
    public Position position;

    public ServicePoint(){}
    public ServicePoint(String name, Integer id, Position position){
        this.name = name;
        this.id = id;
        this.position = position;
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
    public Position getPosition(){
        return position;
    }
    public void setPosition(Position position) {
        this.position = position;
    }


}
