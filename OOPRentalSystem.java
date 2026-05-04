package oop;

import java.util.Scanner;

class Vehicle {
    private final String vehicleName;
    private final double rentPerDay;

    public Vehicle(String vehicleName, double rentPerDay) {
        this.vehicleName = vehicleName;
        this.rentPerDay = rentPerDay;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public double calculateRent(int days) {
        double total = rentPerDay * days;

        if (days > 7) {
            total = total - (total * 0.10);
        }

        return total;
    }
}

class Car extends Vehicle {
    public Car() {
        super("Car", 2000);
    }
}

class Bike extends Vehicle {
    public Bike() {
        super("Bike", 800);
    }
}

public class OOPRentalSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== CAR & BIKE RENTAL SYSTEM (OOP) =====");
        System.out.println("1. Rent Car");
        System.out.println("2. Rent Bike");
        System.out.print("Select option: ");
        int choice = input.nextInt();

        System.out.print("Enter number of days: ");
        int days = input.nextInt();

        Vehicle vehicle;

        switch (choice) {
            case 1:
                vehicle = new Car();
                break;

            case 2:
                vehicle = new Bike();
                break;

            default:
                System.out.println("Invalid Choice!");
                input.close();
                return;
        }

        double totalBill = vehicle.calculateRent(days);

        System.out.println("\nVehicle: " + vehicle.getVehicleName());
        System.out.println("Rent per day: " + vehicle.getRentPerDay() + " PKR");
        System.out.println("Days: " + days);

        if (days > 7) {
            System.out.println("Discount Applied: 10%");
        }

        System.out.println("Total Bill: " + totalBill + " PKR");

        input.close();
    }
}