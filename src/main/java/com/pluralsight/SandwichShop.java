package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        //Get sandwich size
        System.out.println("Which size sandwich do you want? (1 = Regular or 2 = Large)");
        int sandwichSize = myScanner.nextInt();

        //regular sandwich
        if (sandwichSize == 1){
            double sandwichPrice = 5.45;

            //discount
            System.out.println("Enter your age for possible discount: ");
            int age = myScanner.nextInt();

            //student discount
            if (age <= 17) {
                double discount = .9;
                System.out.printf("Your total is $%.2f", sandwichPrice * discount);

            }

            //senior discount
            else if (age >= 65) {
                double discount = .8;
                System.out.printf("Your total is $%.2f", sandwichPrice * discount);

            }

            //regular price
            else {
                System.out.printf("Your total is $%.2f", sandwichPrice);

            }

        }
        else {
            double sandwichPrice = 8.95;

            //discount
            System.out.println("Enter your age for possible discount: ");
            int age = myScanner.nextInt();

            //student discount
            if (age <= 17) {
                double discount = .9;
                System.out.printf("Your total is $%.2f", sandwichPrice * discount);

            }

            //senior discount
            else if (age >= 65) {
                double discount = .8;
                System.out.printf("Your total is $%.2f", sandwichPrice * discount);

            }

            //regular price
            else {
                System.out.printf("Your total is $%.2f", sandwichPrice);

            }

        }
    }
}
