package loops;

public class SumofPrime {
	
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
		
		int n=10;
		int sum=0;
		
		for(int i=0;i<=n;i++) {
			if(isPrime(i)) {
				sum+=i;
				}
		}
		System.out.println(sum);

	}

}
