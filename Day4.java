package com.test;

public class Day4 {

	public static void main(String[] args) {
		//String S1="JAVA";
		//System.out.println(S1);
		//String S1=new String("JAVA PROGRAMMING");
		//System.out.println(S1);
        // String S1="";
        // String S2="Malavika";
         //System.out.println(S1.isEmpty());
         //System.out.println(S2.isEmpty());
		
		//String S1="Call Cat";
		//System.out.println(S1.toUpperCase());
		//System.out.println(S1.toLowerCase());
		//System.out.println(S1.startsWith("Ca"));
		//System.out.println(S1.endsWith("at"));
		//System.out.println(S1.replace("C","B"));
		
		String S1="JAVA";
		String S2="programming";
		//System.out.println(S1);
		//System.out.println(S1.trim());
		//System.out.println(S1.strip());
		//System.out.println(S1.stripLeading());
		//System.out.println(S1.stripTrailing());
		System.out.println(S1.substring(2));
		System.out.println(S1.substring(0,4));
		System.out.println(S1.lastIndexOf("A"));
		System.out.println(S1.lastIndexOf("A"));
		System.out.println(S1.contains("JAVA"));
		System.out.println(S1.concat(S2));
		System.out.println(S1.concat("").concat(S2));
		System.out.println(S1.charAt(2));
		System.out.println(S1.length());
	}
}

