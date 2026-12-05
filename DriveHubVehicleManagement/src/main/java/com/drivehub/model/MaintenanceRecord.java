package com.drivehub.model;

public class MaintenanceRecord {

    private int maintenanceId;
    private int vehicleId;
    private String serviceType;
    private String serviceDate;
    private String description;
    private double cost;
    private String status;

    public MaintenanceRecord() {
    }

    public MaintenanceRecord(int maintenanceId, int vehicleId,
                             String serviceType, String serviceDate,
                             String description, double cost,
                             String status) {

        this.maintenanceId = maintenanceId;
        this.vehicleId = vehicleId;
        this.serviceType = serviceType;
        this.serviceDate = serviceDate;
        this.description = description;
        this.cost = cost;
        this.status = status;
    }

    public int getMaintenanceId() {
        return maintenanceId;
    }

    public void setMaintenanceId(int maintenanceId) {
        this.maintenanceId = maintenanceId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(String serviceDate) {
        this.serviceDate = serviceDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Maintenance #" + maintenanceId
                + " | Vehicle: " + vehicleId
                + " | Service: " + serviceType
                + " | Cost: " + cost;
    }
}