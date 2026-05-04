package procedural;

import java.util.Scanner;

public class ProceduralRentalSystem {

    public static double rentCar(int days) {
        double rentPerDay = 2000;
        return rentPerDay * days;
    }

    public static double rentBike(int days) {
        double rentPerDay = 800;
        return rentPerDay * days;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== CAR & BIKE RENTAL SYSTEM (Procedural) =====");
        System.out.println("1. Rent Car");
        System.out.println("2. Rent Bike");
        System.out.print("Select option: ");
        int choice = input.nextInt();

        System.out.print("Enter number of days: ");
        int days = input.nextInt();

        double totalBill;

        switch (choice) {
            case 1:
                totalBill = rentCar(days);
                System.out.println("Vehicle: Car");
                break;

            case 2:
                totalBill = rentBike(days);
                System.out.println("Vehicle: Bike");
                break;

            default:
                System.out.println("Invalid Choice!");
                input.close();
                return;
        }

        if (days > 7) {
            totalBill = totalBill - (totalBill * 0.10);
            System.out.println("Discount Applied: 10%");
        }

        System.out.println("Days: " + days);
        System.out.println("Total Bill: " + totalBill + " PKR");

        input.close();
    }
}
