package com.ilp2_ella_behan.data.type;

import java.time.LocalTime;

public class Availability {
    private String dayOfWeek;
    private LocalTime from;
    private LocalTime until;

    public Availability(){}
    public Availability(String dayOfWeek, LocalTime from, LocalTime until){
        this.dayOfWeek = dayOfWeek;
        this.from = from;
        this.until = until;
    }

    public String getDayOfWeek(){
        return dayOfWeek;
    }
    private void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }
    public LocalTime getFrom(){
        return from;
    }
    private void setFrom(LocalTime from) {
        this.from = from;
    }
    public LocalTime getUntil(){
        return getUntil();
    }
    private void setUntil(LocalTime until) {
        this.until = until;
    }

}
