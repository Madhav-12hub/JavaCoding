package Arrays;

import java.util.Arrays;

class Solution{
	
	public void Sort(int [] arr, int n) {
		
		if(n ==0) {
			return ;
		}
		
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]>arr[i+1]) {
				int temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
			}
			
			Sort(arr,n-1);
		}
					
	}
	
}

public class BubbleSortWithMethod {

	public static void main(String[] args) {
		
	int[] arr = {64, 25, 12, 22, 11};
	
	Solution obj=new Solution();
	obj.Sort(arr,arr.length);
	
	System.out.println(Arrays.toString(arr));

	}

}
