package Arrays;

import java.util.Arrays;

public class CopyoneArrayToANother {
	public static void main(String [] args) {
		int arr[]= {1,2,3,4,5,7,8};
		int arr2[]=new int [arr.length];
		
		for(int i=0;i<arr.length;i++) {
			arr2[i]=arr[i];	
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(arr2));
		
	}

}
