package com.ilp2_ella_behan.data.type;

import java.time.LocalDate;
import java.time.LocalTime;

public class MedDispatchRec {
    public String id;
    public LocalDate date;
    public LocalTime time;
    public Requirements requirements;
    public LngLatAlt delivery;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public Requirements getRequirements() {
        return requirements;
    }

    public void setRequirements(Requirements requirements) {
        this.requirements = requirements;
    }

    public LngLatAlt getDelivery() {
        return delivery;
    }

    public void setDelivery(LngLatAlt delivery) {
        this.delivery = delivery;
    }

}
