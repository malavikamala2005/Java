package com.test;

public class Bigestnumber {
	

	    static int big(int a, int b) {
	        return (a > b) ? a : b;
	    }

	    static int big(int a, int b, int c) {
	        if (a > b && a > c) {
	            return a;
	        } else if (b > c) {
	            return b;
	        } else {
	            return c;
	        }
	    }

	    public static void main(String[] args) {
	        System.out.println(big(50, 30));
	        System.out.println(big(50, 80, 30));
	    }
	}
