package loops;

import java.util.Scanner;

//input n

public class PrimeNumber {
	
	static boolean isPrime(int n) {
		boolean status =true;
		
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

	public static void main(String[] args) {
		
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter The val");
		int n=Sc.nextInt();
		
		for(int i=0;i<=n;i++) {
			if(isPrime(i)) {
				System.out.println(+i);
			}
			
		}

	}

}
