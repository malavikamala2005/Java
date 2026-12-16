package com.test;

public class Day10p1 {

	//print the number Recursion 
	//static void display(int n) {
		//if(n==0) {
			//return;	
		//}
		//System.out.println(n);
	//	display(n-1);
	//}
	
	//find the factorial using recursion
	static int factorial(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		return n*factorial(n-1);
	}
	
	public static void main(String[] args) {
		//display(5);
		System.out.println("Factorial:"+factorial(5));

	}

}
