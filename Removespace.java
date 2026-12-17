package com.test;


	public class Removespace {
		  public static void main(String[] args) {
		    StringBuffer sb = new StringBuffer("  Hello  ");
		    System.out.println(sb.toString().trim());
		   
		    	    StringBuffer sb1 = new StringBuffer("Hello Malavika Chennai");

		    	    String result = sb1.toString().replace(" ", "");

		    	    System.out.println(result);
		    	  
		    	
		  
		  }
		}


