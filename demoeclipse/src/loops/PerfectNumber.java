package loops;

public class PerfectNumber {

	public static void main(String[] args) {
		
		int val=28;
		int sum=0;
		int original=val;
		
		for(int i=1;i<val;i++) {
			if(val%i==0) {
				sum=sum+i;
				System.out.print(+i+ " " );
			}
		}
		if(original==sum) {
			System.out.println("Perfect Number");
		}else {
			System.out.println("Not Perfect Number");
		}

	}

}
