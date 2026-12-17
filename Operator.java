package com.test;


	public class Operator {
	    public static void main(String[] args) {
	        int a = 10;
	        int b = 5;

	        // 1. Arithmetic Operators
	        System.out.println("Add : " + (a + b));
	        System.out.println("Sub : " + (a - b));
	        System.out.println("Mul : " + (a * b));
	        System.out.println("Div : " + (a / b));
	        System.out.println("Mod : " + (a % b));

	        // 2. Relational Operators
	        System.out.println("a > b : " + (a > b));
	        System.out.println("a < b : " + (a < b));
	        System.out.println("a == b : " + (a == b));
	        System.out.println("a != b : " + (a != b));

	        // 3. Logical Operators
	        System.out.println("(a>5 && b>2) : " + (a > 5 && b > 2));
	        System.out.println("(a>5 || b>10) : " + (a > 5 || b > 10));
	        System.out.println("!(a>b) : " + !(a > b));

	        // 4. Assignment Operators
	        int c = a;
	        c += 5; // c = c + 5
	        System.out.println("c += 5 : " + c);
	        c -= 2;
	        System.out.println("c -= 2 : " + c);

	        // 5. Unary Operators
	        System.out.println("a++ : " + (a++));
	        System.out.println("++a : " + (++a));
	        System.out.println("b-- : " + (b--));

	        // 6. Ternary Operator
	        String result = (a > b) ? "a is big" : "b is big";
	        System.out.println("Ternary : " + result);
	    }
	}


