package com.test;

public class Minimumarray {
	
		  public static void main(String[] args) {
		    int[] arr = {50, 10, 30, 5, 20};

		    int min = arr[0];
		    int secondMin = arr[0];

		    for(int i = 1; i < arr.length; i++) {
		      if(arr[i] < min) {
		        secondMin = min;
		        min = arr[i];
		      } else if(arr[i] < secondMin && arr[i] != min) {
		        secondMin = arr[i];
		      }
		    }

		    System.out.println("Minimum = " + min);
		    System.out.println("Second Minimum = " + secondMin);
		  }
		}

