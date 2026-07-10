/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package day19.discussion;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Capstone {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String mobileNumber;
        int category, promo, choice;
        double amount = 0;
        double totalAmount = 0;
        char again;

        System.out.println("=========================================");
        System.out.println("      DITO LOAD REGISTRATION APP");
        System.out.println("=========================================");

        do {

            System.out.print("\nEnter DITO Mobile Number: ");
            mobileNumber = sc.next();

            System.out.println("\n========== LOAD CATEGORIES ==========");
            System.out.println("1. Data Promos");
            System.out.println("2. Call & Text Promos");
            System.out.println("3. All-in-One Promos");
            System.out.print("Choose Category: ");
            category = sc.nextInt();

            amount = 0;

            switch (category) {

                case 1:
                    System.out.println("\n----- DATA PROMOS -----");
                    System.out.println("1. 2GB - Php 50");
                    System.out.println("2. 5GB - Php 99");
                    System.out.println("3. 10GB - Php 199");
                    System.out.print("Choose Promo: ");
                    promo = sc.nextInt();

                    switch (promo) {
                        case 1:
                            amount = 50;
                            break;
                        case 2:
                            amount = 99;
                            break;
                        case 3:
                            amount = 199;
                            break;
                        default:
                            System.out.println("Invalid Promo!");
                    }
                    break;

                case 2:
                    System.out.println("\n----- CALL & TEXT PROMOS -----");
                    System.out.println("1. Unlimited Text - Php 20");
                    System.out.println("2. Unlimited Calls - Php 50");
                    System.out.println("3. Calls + Text - Php 75");
                    System.out.print("Choose Promo: ");
                    promo = sc.nextInt();

                    switch (promo) {
                        case 1:
                            amount = 20;
                            break;
                        case 2:
                            amount = 50;
                            break;
                        case 3:
                            amount = 75;
                            break;
                        default:
                            System.out.println("Invalid Promo!");
                    }
                    break;

                case 3:
                    System.out.println("\n----- ALL-IN-ONE PROMOS -----");
                    System.out.println("1. Level-Up 99");
                    System.out.println("2. Level-Up 199");
                    System.out.println("3. Level-Up 299");
                    System.out.print("Choose Promo: ");
                    promo = sc.nextInt();

                    switch (promo) {
                        case 1:
                            amount = 99;
                            break;
                        case 2:
                            amount = 199;
                            break;
                        case 3:
                            amount = 299;
                            break;
                        default:
                            System.out.println("Invalid Promo!");
                    }
                    break;

                default:
                    System.out.println("Invalid Category!");
            }

            if (amount > 0) {

                System.out.println("\n========== TRANSACTION SUMMARY ==========");
                System.out.println("Network       : DITO");
                System.out.println("Mobile Number : " + mobileNumber);
                System.out.println("Amount        : Php " + amount);

                System.out.print("\nConfirm Registration?");
                System.out.println("\n1. Yes");
                System.out.println("2. No");
                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                if (choice == 1) {
                    totalAmount += amount;
                    System.out.println("\nLoad Registration Successful!");
                    System.out.println("Thank you for using DITO Load App.");
                } else {
                    System.out.println("\nTransaction Cancelled.");
                }
            }

            System.out.print("\nDo you want another transaction? (Y/N): ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("\n====================================");
        System.out.println("Total Amount Registered: Php " + totalAmount);
        System.out.println("Thank you for using the system!");
        System.out.println("====================================");

        sc.close();
    }
}
