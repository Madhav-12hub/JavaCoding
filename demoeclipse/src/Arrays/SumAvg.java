package Arrays;

public class SumAvg {

	public static void main(String[] args) {
		
		int [] arr= {98,95,94,96,88,99};
		int sum=0;
		int avg=0;
		
		
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		
		avg=sum/arr.length;
	
		
		System.out.println("The sum value : " +sum);
		System.out.println("The avg Value : " +avg);
		
	}

}
