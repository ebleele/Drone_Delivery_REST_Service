package com.ilp2_ella_behan.data.type;

import java.util.List;

public class DronesAvailability {
    private String id;
    private List<Availability> availability;

    public DronesAvailability() {}
    public DronesAvailability(String Id, List<Availability> availability){
        this.id = id;
        this.availability = availability;
    }

    public String getId(){
        return id;
    }
    private void setId(String Id) {
        this.id = id;
    }
    public List<Availability> getAvailability(){
        return availability;
    }
    private void setAvailability(List<Availability> availability) {
        this.availability = availability;
    }
}
