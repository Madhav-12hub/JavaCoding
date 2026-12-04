package Sorting;

import java.util.Arrays;

class Solution{
	public void merge(int [] arr, int low, int high) {
		
		if(low >=high) {
			return;
		}
		int mid=(low+high)/2;
		merge(arr,low,mid);
		merge(arr,mid+1,high);
		mergeSort(arr,low,mid,high);
	}
	
	public void mergeSort(int [] arr, int low,int mid,int high) {
		int start=low;
		int end=mid +1;
		
		while(start <=mid && end <=high) {
			if(arr[start]<=arr[end]) {
				start++;
			}else {
				int value=arr[end];
				int index=end;
				
				while(index > start) {
					arr[index]=arr[index-1];
					index--;
				}
				arr[start]=value;
				
				start++;
				mid++;
				end++;
			}
		}
	}
	
}

public class MergeSort {
	public static void main(String [] args) {
		int arr[]= {12,4,7,2,15,1};
		int n=arr.length;
		
		Solution sol=new Solution();
		sol.merge(arr,0,n-1);
		System.out.println(Arrays.toString(arr));
		
	}

}
