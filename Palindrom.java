package com.test;
  public class Palindrom  {
			  public static void main(String[] args) {
			    String str = "madam";
			    String rev = new StringBuffer(str).reverse().toString();

			    if(str.equals(rev)) {
			      System.out.println(str + " is Palindrome");
			    } else {
			      System.out.println(str + " is NOT Palindrome");
			    }
			 
			   
			    	    int num = 112;
			    	    int temp = num;
			    	    int rev1= 0;

			    	    while(num > 0) {
			    	      int rem = num % 10;
			    	      rev1 = (rev1 * 10) + rem;
			    	      num = num / 10;
			    	    }

			    	    if(temp == rev1) {
			    	      System.out.println(temp + " is Palindrome");
			    	    } else {
			    	      System.out.println(temp + " is NOT Palindrome");
			    	    }
			    	  
			    	
			  
			  }
			

	}


