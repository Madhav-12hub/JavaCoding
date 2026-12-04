package Arrays;

public class KthlargestElement {
	public static void main(String [] args) {
		
		int arr[]= {4,5,7,1,3};
		int kthval=3;
		
		int largest=Integer.MAX_VALUE;
		
		int kthlargest=Integer.MIN_VALUE;
		
		
		for(int i=0;i<kthval;i++) {
			int secondlargest=Integer.MIN_VALUE;
			for(int j=0;i<arr.length;i++) {
				if(arr[j]<largest && arr[j]>secondlargest) {
					secondlargest=arr[j];
				}
			}
			largest=secondlargest;
			kthlargest=secondlargest;
		}
		
		System.out.println(+kthlargest);
		
	}

}
