package com.test;


	import java.util.Scanner;

	public class Gram {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Grams: ");
	        double gram = sc.nextDouble();

	        double pound = gram / 453.592;

	        System.out.println(gram + " grams = " + pound + " pounds");
	    }
	}


