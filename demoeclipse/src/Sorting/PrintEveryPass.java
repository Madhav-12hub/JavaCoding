package Sorting;

import java.util.Arrays;

public class PrintEveryPass {
	public static void main(String[] args) {
		
		int[] arr = {7, 4, 9, 2, 6};
		
		for(int i=0;i<arr.length;i++) {
			int min=i;
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[min]) {
					min=j;
				}
				
			}
			
			
			System.out.println("Pass " +i +" "+ Arrays.toString(arr)); 
			
			int temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
			
			
		}
		
		
	
	}

}
