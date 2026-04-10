package com.pluralsight;
import java.util.Scanner;

public class PayrollApp {
    public static void main(String[] args) {


    // Start of input
        Scanner input = new Scanner(System.in);



    // Name enter
        System.out.print("Enter first name: ");
        String employeeName = input.nextLine();


    // Hours worked
        System.out.print("Enter hours worked: ");
        float hoursWorked = input.nextFloat();



    // Rate of pay
        System.out.print("What is hourly rate?: ");
        float payRate = input.nextFloat();

    //Outputs
        System.out.println("Name entered is: " + employeeName );
        System.out.println("Hours worked are: " + hoursWorked );
        System.out.println("Hourly rate is: " + payRate );




    }
}