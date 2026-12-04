package demoeclipse;

import java.util.Scanner;

public class SwitchCaseSystem {
	public static void main(String [] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the valuess Here");
		String yn="";
		
		
		do {
		System.out.println("Enter value a");
		int a= Sc.nextInt();
		
		System.out.println("Enter value b");
		int b=Sc.nextInt();
		
		System.out.println("Enter the sysmbols here  +, -, %, *,/");
		char c=Sc.next().charAt(0);
		int result=0;
		
		
		switch(c) {
		case '+' -> result=a+b;
		case '-' -> result=a-b;
		case '*' -> result=a*b;
		case '%' -> result=a%b;
		case '/' -> result=a/b;
		default -> System.out.println("Invalid");
		}
		System.out.println("The Result :" +result);
		
		System.out.println("DEBUG: Switch completed");
		
		System.out.println("Do you want to continue ....");
		yn=Sc.next();
		
		}while(yn.equalsIgnoreCase("Yes"));
		
		System.out.println("Calculation done");
	}

}
