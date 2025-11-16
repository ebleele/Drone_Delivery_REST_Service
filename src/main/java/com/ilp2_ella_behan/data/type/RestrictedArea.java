package com.ilp2_ella_behan.data.type;

import java.util.List;

public class RestrictedArea {
    private String name;
    private int id;
    private Limits limits;
    private List<LngLatAlt> vertices;

    public RestrictedArea(){}
    public RestrictedArea(String name, int id, Limits limits, List<LngLatAlt> vertices){
        this.name = name;
        this.id = id;
        this.limits = limits;
        this.vertices = vertices;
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
    public Limits getLimits(){
        return limits;
    }
    private void setLimits(Limits limits) {
        this.limits = limits;
    }
    public List<LngLatAlt> getVertices(){
        return vertices;
    }
    private void setVertices(List<LngLatAlt> vertices) {
        this.vertices = vertices;
    }
}
