package Arrays;

public class SecondSmallest {
	public static void main(String [] args) {
		int [] arr= {8,3,5,1,3};
		
		int smallest=arr[0];
		int ssmallest=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<smallest && arr[i+1]!=arr[i]) {
				ssmallest=smallest;
				smallest=arr[i];
				
			}
		}
		System.out.println("The Second smallest is : "+ssmallest);
	}

}
