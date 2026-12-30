package com.test;
import java.util.Scanner;
public class ScholarshipEligible {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter The Mark(0-100): ");
	        int mark = sc.nextInt();

	        System.out.print("Enter The Family income : ");
	        int income = sc.nextInt();

	        if (mark >= 75 && income <= 200000) {
	            System.out.println("Scholarship Eligible");
	        } else {
	            System.out.println("Scholarship NotEligible ");
	        }
	    }
	
}
