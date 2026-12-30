package com.test;
import java.util.Scanner;
public class ComponentCalculator {
	

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("First number: ");
	        double a = sc.nextDouble();

	        System.out.print("Symbol(+ - * /): ");
	        char op = sc.next().charAt(0);

	        System.out.print("Second number: ");
	        double b = sc.nextDouble();

	        switch (op) {
	            case '+':
	                System.out.println(a + " + " + b + " = " + (a + b));
	                break;
	            case '-':
	                System.out.println(a + " - " + b + " = " + (a - b));
	                break;
	            case '*':
	                System.out.println(a + " * " + b + " = " + (a * b));
	                break;
	            case '/':
	                System.out.println(a + " / " + b + " = " + (a / b));
	                break;
	            default:
	                System.out.println("Wrong symbol ma");
	        }
	    }
	
}
