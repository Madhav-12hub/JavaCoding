package DSA;

import java.util.HashMap;

public class LongestSubArrayWithZero {
	
	public static int method(int[] arr, int k) {
		
		HashMap<Integer, Integer> map=new HashMap<>();
		
		int max=0;
		int sum=0;
		
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
			if(sum==0) {
				max=i+1;
			}else {
				if(map.get(sum)!=null) {
					max=Math.max(max,i-map.get(sum));
				}else {
					map.put(sum, i);
				}
			}
		}
		return max;
		
	}
	
	
	public static void main(String [] args) {
		int arr[]= {15,-2,2,-8,1,7,10,23};
		int maxleng=method(arr,0);
		System.out.println("The LongestArrayLength is " +maxleng);	
	}

}
