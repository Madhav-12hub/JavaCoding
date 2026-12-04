package Arrays;

import java.util.Arrays;

public class BubbleSortRev {
	
	public static void main(String [] args) {
		
		int[] arr = {10, 50, 20, 40, 30};
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<arr.length-1;j++) {
				
				if(arr[j]<arr[j+1]) {
					
					int temp=arr[j];
					
					arr[j]=arr[j+1];
					
					arr[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}
