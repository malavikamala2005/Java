package com.test;


	public class Looping {
	    public static void main(String[] args) {

	        // 1. for loop
	        System.out.println("1. for loop :");
	        for (int i = 1; i <= 3; i++) {
	            System.out.println(i);
	        }

	        // 2. while loop
	        System.out.println("2. while loop :");
	        int j = 1;
	        while (j <= 3) {
	            System.out.println(j);
	            j++;
	        }

	        // 3. do-while loop
	        System.out.println("3. do-while loop :");
	        int k = 1;
	        do {
	            System.out.println(k);
	            k++;
	        } while (k <= 3);

	        // 4. Nested for loop
	        System.out.println("4. Nested loop :");
	        for (int a = 1; a <= 2; a++) {
	            for (int b = 1; b <= 2; b++) {
	                System.out.println(a + " " + b);
	            }
	        }

	        // 5. for-each loop
	        System.out.println("5. for-each loop :");
	        int[] num = {10, 20, 30};
	        for (int n : num) {
	            System.out.println(n);
	        }
	    }
	}


