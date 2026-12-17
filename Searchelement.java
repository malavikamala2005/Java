package com.test;

import java.util.Arrays;

public class Searchelement {
	
		  public static void main(String[] args) {
		  //1.Find searching element 
			  int[] arr = {10, 20, 30, 40, 50};
		    int search = 40;

		    for(int i = 0; i < arr.length; i++) {
		      if(arr[i] == search) {
		        System.out.println("value " + i);
		      }
		    }
		 
		    //2.Find reverse the array
		  
		   
		    	    int[] arr1 = {10, 20, 30, 40, 50};

		    	    for(int i = arr.length - 1; i >= 0; i--) {
		    	      System.out.println(arr[i] + " ");
		    	    }
		  //3.Count the array element
		    	   
		    	    	    int[] arr2 = {10, 20, 30, 40, 50};
		    	    	    System.out.println("Total Elements: " + arr.length);
		    	    	  
		    	    	
		  //4.sort array in descending order
		    	    	    

		    	    	    
		    	    	    int[] arr3 = {10, 50, 20, 40, 30};
		    	    	    Arrays.sort(arr);

		    	    	    for(int i = arr.length - 1; i >= 0; i--) {
		    	    	      System.out.println(arr[i] + " ");
		    	    	    }
		  //5. Second Largest number in array
		    	    	   
		    	    	    	    int[] arr4 = {12, 45, 78, 23, 90, 56};

		    	    	    	    int largest = arr4[0];
		    	    	    	    int second = arr4[0];

		    	    	    	    for(int i = 0; i < arr.length; i++) {
		    	    	    	      if(arr4[i] > largest) {
		    	    	    	        second = largest;
		    	    	    	        largest = arr4[i];
		    	    	    	      }
		    	    	    	      else if(arr4[i] > second) {
		    	    	    	        second = arr4[i];
		    	    	    	      }
		    	    	    	    }

		    	    	    	    System.out.println("Largest: " + largest);
		    	    	    	    System.out.println("Second Largest: " + second);
		    	    	    	  
		   //6.Student marks total  
		    	    	    	    
		    	    	    	    	    int[] marks = {85, 90, 78, 92, 88};
		    	    	    	    	    int total = 0;

		    	    	    	    	    for(int i = 0; i < marks.length; i++) {
		    	    	    	    	      total = total + marks[i];
		    	    	    	    	    }

		    	    	    	    	    System.out.println("Total Marks: " + total);
		    	    	    	    	
		  }
}
		    	
		  
		  
		  
		  

		  
		  
		

