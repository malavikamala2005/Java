package com.test;


	public class Condition {
	    public static void main(String[] args) {
	        int mark = 75;
	        int day = 3;

	        // 1. if statement
	        if (mark >= 35) {
	            System.out.println("1. if : Pass");
	        }

	        // 2. if-else statement
	        if (mark >= 35) {
	            System.out.println("2. if-else : Pass");
	        } else {
	            System.out.println("2. if-else : Fail");
	        }

	        // 3. if-else-if ladder
	        if (mark >= 90) {
	            System.out.println("3. Grade : A");
	        } else if (mark >= 75) {
	            System.out.println("3. Grade : B");
	        } else if (mark >= 35) {
	            System.out.println("3. Grade : C");
	        } else {
	            System.out.println("3. Grade : Fail");
	        }

	        // 4. Nested if
	        if (mark >= 35) {
	            if (mark >= 75) {
	                System.out.println("4. Nested if : Good Pass");
	            }
	        }

	        // 5. switch statement
	        switch (day) {
	            case 1:
	                System.out.println("5. switch : Monday");
	                break;
	            case 2:
	                System.out.println("5. switch : Tuesday");
	                break;
	            case 3:
	                System.out.println("5. switch : Wednesday");
	                break;
	            default:
	                System.out.println("5. switch : Other Day");
	        }
	    }
	}


