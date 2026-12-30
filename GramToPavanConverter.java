package com.test;
import java.util.Scanner;
public class GramToPavanConverter {
	

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter The Gram : ");
	        double gram = sc.nextDouble();

	        double pavan = gram / 8;

	        System.out.println(gram + " gram = " + pavan + " pavan");
	    }
	
}
