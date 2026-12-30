package com.test;
import java.util.Scanner;
public class SalaryCalculatore {
	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Basic Salary: ");
	        double basic = sc.nextDouble();

	        double hra = basic * 0.20; 
	        double da = basic * 0.40;  
	        double pf = basic * 0.12;  

	        double gross = basic + hra + da;
	        double net = gross - pf;

	        System.out.println("HRA = " + hra);
	        System.out.println("DA = " + da);
	        System.out.println("PF = " + pf);
	        System.out.println("Gross Salary = " + gross);
	        System.out.println("Net Salary = " + net);
	    }
	}

