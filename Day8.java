package com.test;

public class Day8 {

	public static void main(String[] args) {
		StringBuffer SB=new StringBuffer("Java Programming");
		//append()-AddString
		//SB.append(" Malavika");
		
		
		//Insert()-InsertString
		//SB.insert(0, " Hello");
		
		//delete()-Delete Character
		//SB.delete(5, 6);
		
		
		//deleteCharAt()-Delete Single Character
		//SB.deleteCharAt(2);
		
		
		//SB.replace(6, 10, "python");
		
		
		//SB.reverse();
		
		//System.out.println(SB.charAt(0));
		//System.out.println(SB.charAt(1));
		
		//SB.setCharAt(0, 'J');
		
		//System.out.println("Length:"+SB.length());
		
		//Capacity for string constructor is initially 16+String Length
		//System.out.println("Capacity:"+SB.capacity());
		
		//System.out.println(SB.substring(0,5));
		//System.out.println(SB.substring(6));
		
		//System.out.println(SB.indexOf("Java"));
		//System.out.println(SB.indexOf("a"));
		
		//System.out.println(SB.indexOf("a"));
		//System.out.println(SB.lastIndexOf("a"));
		
		
		//SB.setLength(5);
		
		String str=SB.toString();
		System.out.println(str);
		System.out.println(str.getClass().getSimpleName());//datatype simple store tha data
		
		
		
		System.out.println(SB);

	}

}
