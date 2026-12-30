package com.test;
import java.util.Scanner;

public class FahrenheittoCelsius {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print(" Enter The Fahrenheit Value : ");
	        double f = sc.nextDouble();

	        double c = (f - 32) * 5 / 9;

	        System.out.println("Celsius: " + c);
	    }
	
}
