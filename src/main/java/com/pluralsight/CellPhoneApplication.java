package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {

    //create a scanner to read user input
    public static Scanner phoneScanner = new Scanner(System.in);

    public static void main(String[] args) {

        //checking for default CellPhone properties
        CellPhone defaultPhone = new CellPhone();
        System.out.println(defaultPhone);

        //create an instance of the CellPhone class
        CellPhone firstPhone = new CellPhone(1234567, "iPhone 13", "T-Mobile", 347101123, "Jackie");
        System.out.println(firstPhone); //how do i format the firstPhone outputs in the command line?

        //ask the user the questions from the exercise
        System.out.print("What is the serial number? (7-digits) ");
        double serialNumber = phoneScanner.nextDouble();

        phoneScanner.nextLine();//remember to eat buffer when going from double to string

        System.out.print("What model is the phone? ");
        String model = phoneScanner.nextLine();

        System.out.print("Who is the carrier? ");
        String carrier = phoneScanner.nextLine();

        System.out.print("What is the phone number? ");
        double phoneNumber = phoneScanner.nextDouble();

        phoneScanner.nextLine();

        System.out.print("Who is the owner of the phone? ");
        String owner = phoneScanner.nextLine();

        System.out.println("-----PHONE SPECS-----");
        //create a new instance using the user input
        CellPhone secondPhone = new CellPhone(serialNumber, model, carrier, phoneNumber, owner);

        //use get methods to display data
        System.out.printf("Serial number: %.0f", secondPhone.getSerialNumber());
        System.out.println();
        System.out.println("Phone model: " + secondPhone.getModel());
        System.out.println("Carrier: " + secondPhone.getCarrier());
        System.out.printf("Phone number: %.0f", secondPhone.getPhoneNumber());
        System.out.println();
        System.out.println("Owner: " + secondPhone.getOwner());

        //System.out.println(secondPhone);

    }

}
