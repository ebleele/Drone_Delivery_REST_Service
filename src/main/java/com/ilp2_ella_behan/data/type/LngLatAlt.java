package com.ilp2_ella_behan.data.type;

public class LngLatAlt {
    private double lng;
    private double lat;
    private double alt;

    public LngLatAlt(){}
    public LngLatAlt(double lng, double lat, double alt){
        this.lng = lng;
        this.lat = lat;
        this.alt = alt;
    }

    public double getLng(){
        return lng;
    }
    private void setLng(double lng) {
        this.lng = lng;
    }
    public double getLat(){
        return lat;
    }
    private void setLat(double lat) {
        this.lat = lat;
    }
    public double getAlt(){
        return alt;
    }
    private void setAlt(double alt) {
        this.alt = alt;
    }

}
