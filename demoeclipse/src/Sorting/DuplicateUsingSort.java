package Sorting;

import java.util.Arrays;

public class DuplicateUsingSort {
	public static void main(String [] args) {
		
//		int[] arr = {5, 2, 5, 1, 2, 8, 1};
		
		int[] arr = {4, -2, 7, -9, 0, 3, -1};
		
		int countSwap=0;
		
		for(int i=0;i<arr.length;i++) {
			int min=i;
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[min]) {
					min=j;
				}
				
			}
			
			int temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
			
			if(min !=i) {
			countSwap++;
			}
			
		}
	
		System.out.println("The Swaps : " +countSwap);
		
		
		System.out.println(Arrays.toString(arr));
		
	}

}
