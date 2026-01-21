import java.util.Scanner;

public class ShippingCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Destination (1 = Bangkok/Metropolitan, 2 = Upcountry): ");
        int destination = sc.nextInt();

        System.out.print("Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Express service? (true/false): ");
        boolean express = sc.nextBoolean();

        System.out.print("VIP member? (true/false): ");
        boolean vip = sc.nextBoolean();

        double cost = 0;

        // Calculate base shipping cost
        if (destination == 1) { // Bangkok & Metropolitan
            if (weight <= 1) cost = 40;
            else if (weight <= 3) cost = 60;
            else if (weight <= 5) cost = 80;
            else cost = 100;
        } else if (destination == 2) { // Upcountry
            if (weight <= 1) cost = 60;
            else if (weight <= 3) cost = 90;
            else if (weight <= 5) cost = 120;
            else cost = 150;
        } else {
            System.out.println("Invalid destination!");
            return;
        }

        // Express service fee
        if (express) {
            cost += 30;
        }

        // VIP discount 20%
        if (vip) {
            cost *= 0.8;
        }

        System.out.println("Total shipping cost = " + cost + " THB");
        sc.close();
    }
}
