package com.skd.carrymechanics.carry;

public class CarryDataHolder {
    private CarryData data = new CarryData();

    public CarryData get() { return data; }

    public void set(CarryData data) { this.data = data != null ? data : new CarryData(); }
}
