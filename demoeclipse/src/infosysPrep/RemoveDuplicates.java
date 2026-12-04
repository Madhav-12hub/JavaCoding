package infosysPrep;

import java.util.Arrays;

public class RemoveDuplicates {
	public static void main(String [] args) {
		
		int arr[]= {1,2,2,3,4,4,5,6,6,7};
		
		int index=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=arr[index]) {
				arr[index+1]=arr[i];
				index++;
			}
			
		}
		System.out.println(Arrays.toString(Arrays.copyOf(arr,index+1)));
	}

}
