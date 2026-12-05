package com.drivehub.model;

public class TestVehicle {

    public static void main(String[] args) {

        Car car = new Car(
                1,
                "KDA 123A",
                "Toyota",
                "Corolla",
                2022,
                "White",
                "Petrol",
                "Available",
                "Company transport vehicle"
        );

        Truck truck = new Truck(
                2,
                "KDB 456B",
                "Isuzu",
                "NPR",
                2021,
                "Blue",
                "Diesel",
                "Available",
                "Delivery truck"
        );

        Motorcycle motorcycle = new Motorcycle(
                3,
                "KDC 789C",
                "Honda",
                "CB125",
                2023,
                "Black",
                "Petrol",
                "Available",
                "Delivery motorcycle"
        );

        System.out.println("===== DRIVEHUB VEHICLES =====");

        System.out.println("Vehicle 1:");
        System.out.println("Type: " + car.getVehicleType());
        System.out.println("Details: " + car);

        System.out.println();

        System.out.println("Vehicle 2:");
        System.out.println("Type: " + truck.getVehicleType());
        System.out.println("Details: " + truck);

        System.out.println();

        System.out.println("Vehicle 3:");
        System.out.println("Type: " + motorcycle.getVehicleType());
        System.out.println("Details: " + motorcycle);
    }
}
