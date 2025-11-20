package com.ilp2_ella_behan.data.type;

public class LngLatAlt {
    public Double lng;
    public Double lat;
    public Double alt;

    public LngLatAlt(){}
    public LngLatAlt(Double lng, Double lat, Double alt){
        this.lng = lng;
        this.lat = lat;
        this.alt = alt;
    }

    public Double getLng(){
        return lng;
    }
    public void setLng(Double lng) {
        this.lng = lng;
    }
    public Double getLat(){
        return lat;
    }
    public void setLat(Double lat) {
        this.lat = lat;
    }
    public Double getAlt(){
        return alt;
    }
    public void setAlt(Double alt) {
        this.alt = alt;
    }

}
