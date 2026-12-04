package loops;

import java.util.Scanner;

// factorail 4= 4*3*2*1=24
public class Factorial {
	public static void main(String [] args) {
		System.out.println("Main Method Started");
		Scanner Sc=new Scanner(System.in);
		System.out.println("ENter the factorial Value");
		int n=Sc.nextInt();
		
		System.out.println("The fact val : " +isFactorial(n));
		System.out.println("Main Methos Ended");	
	}
	
	static int fact=1;
	static int isFactorial(int n) {
		
		for(int i=n;i>=1;i--) {
			fact=fact*i;
		}
		
		return fact;
		
		
	}

}
