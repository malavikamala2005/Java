package com.test;
import java.util.Scanner;
public class SimpleIntersestCalculator {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Principal Amount: ");
	        double p = sc.nextDouble();

	        System.out.print("Rate of Interest: ");
	        double r = sc.nextDouble();

	        System.out.print("Time (years): ");
	        double t = sc.nextDouble();

	        double si = (p * r * t) / 100;

	        System.out.println("Simple Interest = " + si);
	        System.out.println("Total Amount = " + (p + si));
	    }
	
}
