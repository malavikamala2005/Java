package com.test;

public class Day10 {
//No arguments and No return type or value
	//static void display() {
		//System.out.println("Welcome to Malavika");
	//}
	
	//static void add() {
		//int a=10;
		//int b=40;
		//int add=a+b;
		//System.out.println(add);
		
	//}
	
	//With Argument And No Return type or value
	//static void add(int a,int b) {
		//System.out.println("Sum:"+(a+b));
	//}
	
	//static void add(int a,int b,int c,int d) {
		//System.out.println("Sum:"+(a+b+c+d));
	//}
	
	//No Argument and with return type or value
	//static int add() {
	//int	a=10;
	//int b=4;
	//return a+b;
	//}
	
	//With argument and With return type or value
	//static int add(int a,int b,int c) {
		//return a+b+c;
	//}
	
	//find odd number or even number using method
	//static void check(int n) {
		//if(n%2==0) {
			//System.out.println("Even number-"+n);
		//}
		//else {
			//System.out.println("Odd number-"+n);
		//}
	//}
	
	//Find the Square using method
	
	//static int square(int n) {
		//return n*n;
	//}
	
	//Find Cube using method
	//static int Cube(int n) {
		//return n*n*n;
	//}
	
	//Find maximum number of two numbers
	//static int max(int a,int b) {
		//if(a>b) {
			//return a;
		//}
		//else {
		//	return b;
		//}
	//}
	
	//Method overloading-Different number of arguments
	//static int add(int a,int b) {
		//return a+b;
	//}
	//static int add(int a,int b,int c) {
		//return a+b+c;
	//}
	//static int add(int a,int b,int c,int d) {
		//return a+b+c+d;
	//}
	
	//static int add(int a,int b,int c,int d) {
		//return a+b+c+d;
	//}
	//static double add(double a,double b) {
		//return a+b;
//	}
	//static String add(String a,String b) {
	//	return a+b;
	//}

	static void display(int a,String b) {
		System.out.println(a+" "+b);
	}
	static void display(String b,int a) {
		System.out.println(b+" "+a);
	}
	public static void main(String[] args) {
		//display();
        //add();
		//add(90,10);
		//add(60,70);
		//add(1,2,3,4);
		//System.out.println(add());
		//int answer=add();
		//System.out.println("Sum:"+answer);
		//System.out.println(add(10,20,30));
		//check(10);
		//check(5);
		//check(4);
		//System.out.println("Square:"+square(5));
		//System.out.println("Square:"+square(10));
		//System.out.println("Square:"+square(4));
		//System.out.println("Cube:"+Cube(5));
		//System.out.println("Cube:"+Cube(4));
		//System.out.println("Cube:"+Cube(3));
		//System.out.println("Cube:"+Cube(2));
		//System.out.println("Maxiimum:"+max(10,20));
		//System.out.println("Maxiimum:"+max(1,20));
		//System.out.println("Maxiimum:"+max(100,230));
		//System.out.println(add(10,20));
		//System.out.println(add(10,20,30));
		//System.out.println(add(10,20,30,40));
		//System.out.println(add(10,20));
		//System.out.println(add(1.5,2.4));
		//System.out.println(add("s","r"));
		display(10,"malavika");
		display("malavika",50);
	}

}
