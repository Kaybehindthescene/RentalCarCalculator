package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {
    static void main() {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter pickup date");
        String pickupDate = myScanner.nextLine();

        System.out.println("Enter the number of days wanted for rental:");
        int numberOfDays = myScanner.nextInt();
        myScanner.nextLine();

        System.out.println("Do you want a toll tag (3.95 a day)? (yes/no)?");
        String tollTag = myScanner.nextLine();

        System.out.println("Do you want a gps (2.95 a day)?(yes/no)? ");
        String gps =myScanner.nextLine();

        System.out.println("Do you want roadside assistance (3.95 a day)? (yes or no)");
        String roadAssistance = myScanner.nextLine();


        System.out.println("What is your current age?");
        int currentAge = myScanner.nextInt();

        double baseCost = 29.99 * numberOfDays;
        double optionCost = 0.0;

        switch (tollTag){
            case "yes":
                optionCost += 3.95 * numberOfDays;
                break;
            case "no":
                break;
        }

        switch (gps){
            case "yes":
                optionCost += 2.95 * numberOfDays;
                break;
            case "no":
                break;
        }

        switch (roadAssistance){
            case "yes":
                optionCost += 3.95 * numberOfDays;
                break;
            case "no":
                break;
        }


        double surcharge = 0.0;
        if (currentAge < 25){
            surcharge = baseCost * .30;
        }

        double totalCost = baseCost + optionCost + surcharge;
        System.out.printf("The total cost is: $%.2f\n", totalCost );





        }



    }

