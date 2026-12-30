package com.test;
import java.util.Scanner;
public class CelsiustoKelvin {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("1. Celsius to Kelvin");
	        System.out.println("2. Kelvin to Celsius");
	        System.out.print("Choice one (1 or 2): ");
	        int choice = sc.nextInt();

	        if (choice == 1) {
	            System.out.print("Enter the Celsius value : ");
	            double c = sc.nextDouble();
	            double k = c + 273.15;
	            System.out.println(c + " C = " + k + " K");

	        } else if (choice == 2) {
	            System.out.print("Enter the Kelvin value: ");
	            double k = sc.nextDouble();
	            double c = k - 273.15;
	            System.out.println(k + " K = " + c + " C");

	        } else {
	            System.out.println("Wrong choice ");
	        }
	    }
	
}
