package com.ilp2_ella_behan.data.type;

public class Limits {
    private int lower;
    private int upper;

    public Limits(){}
    public Limits(int lower, int upper){
        this.lower = lower;
        this.upper = upper;
    }

    public int getLower(){
        return lower;
    }
    private void setLower(int lower) {
        this.lower = lower;
    }
    public int getUpper(){
        return upper;
    }
    private void setUpper(int upper) {
        this.upper = upper;
    }
}
