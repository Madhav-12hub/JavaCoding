package loops;

import java.util.Scanner;

public class GCD {

	public static void main(String[] args) {
		
		Scanner Sc=new Scanner(System.in);
		
		System.out.println("Enter the a Value");
		int a=Sc.nextInt();
		System.out.println("Enter the b value");
		int b=Sc.nextInt();
		
		
		while(b!=0) {
			int temp=a%b;
			a=b;
			b=temp;
		}
		
		System.out.println("The greates Common Divisor is : "+a);
	}

}
