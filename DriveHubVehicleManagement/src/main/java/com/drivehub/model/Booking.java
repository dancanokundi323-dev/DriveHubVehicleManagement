package com.drivehub.model;

public class Booking {

    private int bookingId;
    private int vehicleId;
    private int driverId;
    private String startDate;
    private String endDate;
    private String purpose;
    private String status;

    public Booking() {
    }

    public Booking(int bookingId, int vehicleId, int driverId,
                   String startDate, String endDate,
                   String purpose, String status) {

        this.bookingId = bookingId;
        this.vehicleId = vehicleId;
        this.driverId = driverId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.purpose = purpose;
        this.status = status;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking #" + bookingId
                + " | Vehicle: " + vehicleId
                + " | Driver: " + driverId
                + " | " + startDate + " to " + endDate;
    }
}