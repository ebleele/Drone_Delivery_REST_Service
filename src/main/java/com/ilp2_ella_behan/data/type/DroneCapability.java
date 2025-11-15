package com.ilp2_ella_behan.data.type;

public class DroneCapability {
    private boolean cooling;
    private boolean heating;
    private double capacity;
    private int maxMoves;
    private double costPerMove;
    private double costInitial;
    private double costFinal;

    public DroneCapability(){}
    public DroneCapability(boolean cooling, boolean heating, double capacity,
                           int maxMoves, double costPerMove,
                           double costInitial, double costFinal) {
        this.cooling = cooling;
        this.heating = heating;
        this.capacity = capacity;
        this.maxMoves = maxMoves;
        this.costPerMove = costPerMove;
        this.costInitial = costInitial;
        this.costFinal = costFinal;
    }

    public boolean getCooling(){
        return cooling;
    }
    public void setCooling() {
        this.cooling = cooling;
    }
    public boolean getHeating(){
        return heating;
    }
    public void setHeating() {
        this.heating = heating;
    }
    public double getCapacity(){
        return capacity;
    }
    public void setCapacity() {
        this.capacity = capacity;
    }
    public int getMaxMoves(){
        return maxMoves;
    }
    public void setMaxMoves() {
        this.maxMoves = maxMoves;
    }
    public double getCostPerMove(){
        return costPerMove;
    }
    public void setCostPerMove() {
        this.costPerMove = costPerMove;
    }
    public double getCostInitial(){
        return costInitial;
    }
    public void setCostInitial() {
        this.costInitial = costInitial;
    }
    public double getCostFinal(){
        return costFinal;
    }
    public void setCostFinal() {
        this.costFinal = costFinal;
    }
}
