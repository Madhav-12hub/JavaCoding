package loops;

import java.util.Scanner;

public class PrimeNumberNth {
	
	static boolean isPrime(int n) {
		boolean status=true;
		
		if(n==0 || n==1) {
			status=false;
		}
		
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}
	
	
	
	public static void main(String [] args) {
		
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the nth value: ");
		int nthval=Sc.nextInt();//4
		int count=0;
		
	
		for(int i=0;i<=100;i++) {
			if(isPrime(i)) {
				count++;
				//System.out.println(i+ " - " +count);
			}
			if(nthval==count) {
				System.out.println(i);
				break;
			}
			
		}
		
		
	
	}
}
