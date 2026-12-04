package loops;

import java.util.Scanner;

public class LargestPrime {
	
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
		int max=Integer.MIN_VALUE;
		
		for(int i=0;i<=val;i++) {
			if(isPrime(i)) {
				max=Math.max(max, i);
			}
			
		}
		System.out.println("The largest val : " + max);

	}

}
