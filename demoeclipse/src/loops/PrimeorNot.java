package loops;

import java.util.Scanner;

public class PrimeorNot {
	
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
		
		Scanner Sc= new Scanner(System.in);
		System.out.println("Emter the VAL");
		int val=Sc.nextInt();
		
		if(isPrime(val)) {
			System.out.println("This is a prime number");
		}else {
			System.out.println("Not Prime");
		}
		

	}

}
