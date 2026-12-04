package Arrays;

import java.util.ArrayList;
import java.util.List;

public class PreviousNext {
	public static void main(String [] args) {
		int arr[]= {10,20,30,40,50,60};
		int sum=0;
		
		List <Integer> val=new ArrayList<>();
		
		for(int i=0;i<arr.length;i++) {
			if(i==0) {
				sum=arr[i]+arr[i+1];
				val.add(sum);
				
			}else if(i==arr.length-1) {
				sum=arr[i-1]+arr[i];
				val.add(sum);
				
				
			}else {
				sum=arr[i-1]+arr[i+1];
				val.add(sum);
			}
		}
		
		System.out.println(val);
	}

}
