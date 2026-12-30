package com.test;
import java.util.Scanner;

public class EbBillVCalculator {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter The Unit: ");
	        int units = sc.nextInt();

	        double bill = 0;

	        if (units <= 200) {
	            bill = 0;
	        } else if (units <= 400) {
	            bill = (units - 200) * 4.70;
	        } else if (units <= 500) {
	            bill = (200 * 4.70) + (units - 400) * 6.30;
	        } else if (units <= 600) {
	            bill = (300 * 4.70) + (100 * 6.30) + (units - 500) * 8.40;
	        } else if (units <= 800) {
	            bill = (300 * 4.70) + (100 * 6.30) + (100 * 8.40) + (units - 600) * 9.45;
	        } else if (units <= 1000) {
	            bill = (300 * 4.70) + (100 * 6.30) + (100 * 8.40) + (200 * 9.45) + (units - 800) * 10.50;
	        } else {
	            bill = (300 * 4.70) + (100 * 6.30) + (100 * 8.40) + (200 * 9.45) + (200 * 10.50) + (units - 1000) * 11.55;
	        }

	        System.out.println("Units: " + units);
	        System.out.println("EB Bill: Rs. " + bill);
	    }
	}