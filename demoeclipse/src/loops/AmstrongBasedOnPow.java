package loops;

import java.util.Scanner;

public class AmstrongBasedOnPow {
	
	static boolean isAmstrong(int n) {
		int r=0;
		int original =n;
		int sum=0;
		String val=Integer.toString(n);
		int digit=val.length();
	
		
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum=(int) (sum+Math.pow(r,digit));	
		
		}
		
		return sum==original;
	}
	
	
	public static void main(String [] args) {
		
		Scanner Sc=new Scanner(System.in);
		System.out.println("ENter the values");
		int n=Sc.nextInt();
		
		boolean ans=isAmstrong(n);
		
		if(ans) {
			System.out.println("The given NUmber is AMstrong number " +n);
		}
		else {
			System.out.println("Not an AmstrongNUmber " +n);
		}
	}

}
