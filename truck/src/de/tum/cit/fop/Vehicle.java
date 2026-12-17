package de.tum.cit.fop;

public class Vehicle<T> {

    protected int capacity;
    protected VehicleType vehicleType;

    public Vehicle(int capacity, VehicleType vehicleType) {
        this.capacity = capacity;
        this.vehicleType = vehicleType;
    }

    public Vehicle() {

    }
}
