package com.test;


	import java.time.LocalDateTime;
	import java.time.format.DateTimeFormatter;

	public class Date {
	    public static void main(String[] args) {
	        LocalDateTime now = LocalDateTime.now();

	        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

	        System.out.println("Local Date and Time: " + now.format(format));
	    }
	}


