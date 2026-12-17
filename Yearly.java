package com.test;

import java.util.Scanner;

public class Yearly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Monthly Salary: ");
        double monthly = sc.nextDouble();

        double yearly = monthly * 12;
        double weekly = monthly / 4.33; // 1 month = 4.33 weeks
        double daily = monthly / 30;

        System.out.println("Yearly Salary = " + yearly);
        System.out.println("Monthly Salary = " + monthly);
        System.out.println("Weekly Salary = " + weekly);
        System.out.println("Daily Salary = " + daily);
    }
}