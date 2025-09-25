package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);

        //Get sandwich size
        System.out.println("Which size sandwich do you want? (1 = Regular or 2 = Large) ");
        int sandwichSize = myScanner.nextInt();

        //Get age
        System.out.println("What is your age? ");
        int age = myScanner.nextInt();
        myScanner.nextLine();

        //Loaded?
        System.out.println("Do you want your sandwich loaded? (Yes / No)");
        String isLoaded = myScanner.nextLine();

        double sandwichPrice;
        double loadedUpcharge = 0;
        double discount;

        //pick size
        if (sandwichSize == 1) {
             sandwichPrice = 5.45;
        }
        else {
             sandwichPrice = 8.95;
        }

        //loaded upcharge
        if (isLoaded.equalsIgnoreCase("Yes")){
            if (sandwichSize == 1) {
                 loadedUpcharge = 1;
            }
            else {
                 loadedUpcharge = 1.75;
            }
        }

        // discounts
        if (age <= 17) {
             discount = .9;
        }
        else if (age >= 65) {
             discount = .8;
        }
        else {
             discount = 1;
        }

        double total = (sandwichPrice + loadedUpcharge) * discount;

        System.out.printf("Your total is $%.2f", total);








    }
}
