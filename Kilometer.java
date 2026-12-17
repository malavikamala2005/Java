package com.test;


	import java.util.Scanner;

	public class Kilometer {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("1. Km to Miles");
	        System.out.println("2. Miles to Km");
	        System.out.print("Choose: ");
	        int choice = sc.nextInt();

	        if (choice == 1) {
	            System.out.print("Enter Kilometers: ");
	            double km = sc.nextDouble();
	            double miles = km * 0.621371;
	            System.out.println(km + " Km = " + miles + " Miles");
	        } else {
	            System.out.print("Enter Miles: ");
	            double miles = sc.nextDouble();
	            double km = miles * 1.60934;
	            System.out.println(miles + " Miles = " + km + " Km");
	        }
	    }
	}


