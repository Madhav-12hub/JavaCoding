package loops;

import java.util.Scanner;

public class PrimePalindrome {
	static boolean isPrime(int n) {
		boolean status=true;
		if(n==0 || n==1) {
			status=false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status=false;
			}
		}
		return status;
	}
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the end value");
		int val =Sc.nextInt();
		int original=val;
		int rev=0;
		
		boolean value=isPrime(val);
		
		while(val!=0) {
			int temp=val%10;
			rev=rev*10+temp;
			val=val/10;
		}
		if( value && original==rev) {
			System.out.println(+original + " Is prime palindrome");
		}
		
	}

}
