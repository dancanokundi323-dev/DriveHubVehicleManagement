package com.drivehub.model;

public class Motorcycle extends Vehicle {

    public Motorcycle() {
        super();
    }

    public Motorcycle(int vehicleId, String plateNumber, String make,
                      String model, int year, String color,
                      String fuelType, String status, String description) {

        super(vehicleId, plateNumber, make, model, year,
              color, fuelType, status, description);
    }

    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }
}