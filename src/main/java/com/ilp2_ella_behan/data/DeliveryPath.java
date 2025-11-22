package com.ilp2_ella_behan.data;

import java.util.List;

public class DeliveryPath {
    private String deliveryId;
    private List<Position> flightPath;

    public String getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(String deliveryId) {
        this.deliveryId = deliveryId;
    }

    public List<Position> getFlightPath() {
        return flightPath;
    }

    public void setFlightPath(List<Position> flightPath) {
        this.flightPath = flightPath;
    }
}
