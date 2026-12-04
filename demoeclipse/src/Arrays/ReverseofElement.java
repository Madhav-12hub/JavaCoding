package Arrays;
import java.util.Arrays;


public class ReverseofElement {
	public static void main(String [] args) {
		int arr[]= {11,12,13,14,15,16};
		
		
		for(int i=0;i<arr.length;i++) {
			int nums=arr[i];	
			int rev=0;
		while(nums>0) {
			int temp=nums%10;
			nums=nums/10;
			rev=rev*10+temp;
		}
			
		arr[i]=rev;
	
		}
		
		
		System.out.println(Arrays.toString(arr));
	}

}
