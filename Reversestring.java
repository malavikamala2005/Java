package com.test;


	public class Reversestring {
		  public static void main(String[] args) {
		    String str = "Chennai";
		    System.out.println(new StringBuilder(str).reverse());
		    
		            String str1 = "Java";
		    	    String rev = "";

		    	    for(int i = str1.length() - 1; i >= 0; i--) {
		    	      rev = rev + str1.charAt(i);
		    	    }
		    	    System.out.println(rev);
		    	  }
		    	}
		    	  
		


