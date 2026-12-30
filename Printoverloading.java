package com.test;

public class Printoverloading {
	
	    static void print(String name) {
	        System.out.println("Name: " + name);
	    }

	    static void print(int age) {
	        System.out.println("Age: " + age);
	    }

	    static void print(double marks) {
	        System.out.println("Marks: " + marks);
	    }

	    public static void main(String[] args) {
	        print("Malavika");
	        print(21);
	        print(95.5);
	    }
	}
