package com.test;
import java.util.Scanner;

public class PrimeNumber {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Start the number : ");
	        int start = sc.nextInt();

	        System.out.print("End the number: ");
	        int end = sc.nextInt();

	        int count = 0;

	        for (int n = start; n <= end; n++) {
	            boolean isPrime = true;

	            if (n <= 1) {
	                isPrime = false;
	            } else {
	                for (int i = 2; i < n; i++) {
	                    if (n % i == 0) {
	                        isPrime = false;
	                        break;
	                    }
	                }
	            }

	            if (isPrime) {
	                System.out.print(n + " ");
	                count++;
	            }
	        }

	        System.out.println();
	        System.out.println("Total Prime Numbers: " + count);
	    }
	}

