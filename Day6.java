package com.test;

//import java.time.LocalTime;
//import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Day6 {

	public static void main(String[] args) {
		
		LocalTime t=LocalTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(t.format(f));
		LocalDate d=LocalDate.now();
		System.out.println(d);
		DateTimeFormatter f1=DateTimeFormatter.ofPattern("dd/MMMM/yyyy");
		System.out.println(d.format(f1));
		
		DateTimeFormatter f2=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		System.out.println(d.format(f2));
		
		DateTimeFormatter f3=DateTimeFormatter.ofPattern("EEEE,dd MMMM yyyy");
		System.out.println(d.format(f3));
		//System.out.println(f1);
		//LocalTime t=LocalTime.now();
		//System.out.println(t);
		
		//LocalTime t=LocalTime.of(10,20,15);
		//System.out.println(t);
		
		//System.out.println("Hour:"+t.getHour());
		//System.out.println("Minute:"+t.getMinute());
		//System.out.println("Second:"+t.getSecond());
		//System.out.println("After 2 Hours:"+t.plusHours(2));
		//System.out.println("After 30 Minutes:"+t.plusMinutes(30));
		//System.out.println("Before 10 Seconds:"+t.minusSeconds(10));
		
		//LocalDateTime dt=LocalDateTime.now();
		//System.out.println(dt);
		
		//LocalDateTime dt=LocalDateTime.of(1997,12,9,6,30,15);
		//System.out.println(dt);
		//System.out.println("Year:"+dt.getYear());
		//System.out.println("Month:"+dt.getMonthValue());
		//System.out.println("Month:"+dt.getMonth());
		//System.out.println("Day:"+dt.getDayOfMonth());
		//System.out.println("Hours:"+dt.getHour());
		//System.out.println("After 5 Days:"+dt.plusDays(5));
		//System.out.println("After 2 Hours:"+dt.plusHours(2));
		//System.out.println("After 28 Years:"+dt.plusYears(28));
		//System.out.println("Date:"+dt.toLocalDate());
		//System.out.println("Time:"+dt.toLocalTime());
		
	}

}
