package com.drivehub.model;

public abstract class Vehicle {

    private int vehicleId;
    private String plateNumber;
    private String make;
    private String model;
    private int year;
    private String color;
    private String fuelType;
    private String status;
    private String description;

    public Vehicle() {
    }

    public Vehicle(int vehicleId, String plateNumber, String make,
                   String model, int year, String color,
                   String fuelType, String status, String description) {

        this.vehicleId = vehicleId;
        this.plateNumber = plateNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.fuelType = fuelType;
        this.status = status;
        this.description = description;
    }

    // Abstract method - implemented by child classes
    public abstract String getVehicleType();

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return plateNumber + " - " + make + " " + model;
    }
}