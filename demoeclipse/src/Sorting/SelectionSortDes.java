package Sorting;

import java.util.Arrays;

public class SelectionSortDes {
	public static void main(String [] args) {
		
		int arr[]= {12, 4, 19, 7, 2, 15};
		
		for(int i=0;i<arr.length;i++) {
			int min=i;
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]>arr[min]) {
					min=j;
				}
			}
			
			int temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
		}
		
		System.out.println(Arrays.toString(arr));
	}

}
