package com.test;
//import java .util.Date;
//import java.util.Calendar;
import java.time.LocalDate;
public class Day5 {

	public static void main(String[] args) {
		
		LocalDate D=LocalDate.now();
		System.out.println("Date:"+D);
		System.out.println("Year:"+D.getYear());
		System.out.println("Month:"+D.getMonth());
		System.out.println("Day:"+D.getDayOfMonth());
		System.out.println("Month:"+D.getMonthValue());
		System.out.println("After 10 Days"+D.plusDays(10));
		System.out.println("Before 5 Days"+D.minusDays(5));
		System.out.println("After 2 Months"+D.plusMonths(2));
		System.out.println("After 10 Year"+D.plusYears(10));
		System.out.println("Leap Year:"+D.isLeapYear());
		 
     //String S= "Sivaranjani,malavika,saravanan,sarathi,vinothkumar ";
     //System.out.println(S.repeat(2));
		//Date D=new Date();
		//System.out.println("Current Date and Time:"+D);
		//Date D=new Date();
		//System.out.println(D.getTime());
	//	Calendar C=Calendar.getInstance();
		//System.out.println("Year:"+C.get(Calendar.YEAR));
		//System.out.println("Month:"+(C.get(Calendar.MONTH)+1));
		//System.out.println("Day:"+C.get(Calendar.DAY_OF_MONTH));
		//System.out.println("Day:"+C.get(Calendar.DAY_OF_WEEK));
		//Calendar cal=Calendar.getInstance() ;
		//System.out.println(cal.getTime());
		//System.out.println(cal.get(Calendar.YEAR));
		//System.out.println(C.get(Calendar.MONTH)+1);
		//System.out.println(cal.get(Calendar.DAY_OF_MONTH));
		//System.out.println(cal.get(Calendar.HOUR_OF_DAY));
		//System.out.println(cal.get(Calendar.MINUTE));
		//System.out.println(cal.get(Calendar.SECOND));
		
		//Calendar C=Calendar.getInstance();
		//C.set(Calendar.YEAR,2026);
		//C.set(Calendar.MONTH,Calendar.DECEMBER);
		//C.set(Calendar.DATE,6);
		//System.out.println(C.getTime());
		
		
		//Add 10 Days and Subtract in 5 Days
		
		//Calendar C=Calendar.getInstance();
		//C.add(Calendar.DATE,-5);
    //	System.out.println("After -5 Days:"+C.getTime());
		//System.out.println("Before 5 Days:"+C.getTime());
		
		// ADD MONTHS AND YEARS
		//Calendar C=Calendar.getInstance();
		//C.add(Calendar.MONTH,2);
		//C.add(Calendar.YEAR,10);
		//System.out.println(C.getTime());
		
		
     }

}
