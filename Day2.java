package com.test;

public class Day2 {
	public static void main(String[]args) {
		//int x=10;
		//System.out.println(x<5 && x>10);
		//int marks=50;
		//int att=80;
		//System.out.println(marks>=35 && att>=75); 
		
		//int x=10;
		//int y=20;
		//System.out.println(x==y ||x!=y);
		
		//int x=10;
		//int y=10;
		//System.out.println(!(x!=y));
		
		//int x=5;
		//int y=x--;
		//System.out.println("x:"+x);
		//System.out.println("y:"+y);
		
		
		//float c=100;
		//float f;
		//f=(float)((1.8*c)+32);
		//System.out.println(f);
		
		//float f=98;
		//float c;
		//c=(float)((f-32)/1.8);
		//System.out.println(c);
		
		//int radious=5;
		//float area=(float)(3.14*radious*radious);
		//System.out.println(area);
		
		//int b=10;
		//int h=20;
		//int area=(b*h)/2;
		//System.out.println(area);
		
		//int side=4;
		//int area=side*side;
		//System.out.println(areaa);
		
		//control statment
		
		//int age=20;
		//if(age>=18) {
			//System.out.println("Eligible to vote");
		//}
		//if(age<18) {
			//System.out.println("Not Eligible to vote");
		//}
	
		//int mark=60;
		//if(mark>=35) {
			//System.out.println("pass");
	//	}
		//if(mark<=35) {
			//System.out.println("Fail");
	//	}
	
		int mark=80;
		if(mark>=35) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
		
		int num=10;
		if(num%2==0) {
			System.out.println("Even number");
		}
		else {
			System.out.println("Odd number");
		}
		
		
		char check='a';
				if(check=='A'||check=='E'||check=='I'||check=='O'||check=='U'||
					check=='a'||check=='e'||check=='i'||check=='o'||check=='u') {
					System.out.println("vowels");
				}
				else {
					System.out.println("NOt A vowels");
				}
		
		int a=100;
		int b=10;
		if(a>b) {
			System.out.println(a+"- A is Biggest value");
		}
		else {
			System.out.println(b+"- B is Biggest value");
		}
	
	
	}
}
