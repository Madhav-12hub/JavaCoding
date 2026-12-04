package Arrays;

import java.util.Arrays;

public class MissingRepeating {
	public static void main(String [] args) {
		int arr[]= {4,3,6,2,1,1};
		
		int [] hasharr=new int [arr.length+1];
		
		int repeating=0;
		int missing=0;
		for(int i=0;i<arr.length;i++) {
			hasharr[arr[i]]++;
		}
		
		for(int i=0;i<hasharr.length;i++) {
			if(hasharr[i]==2) {
				repeating=i;
			}else if(hasharr[i]==0) {
				missing=i;
			}
		}
		System.out.println("the repeating value is " +repeating);
		System.out.println("the missng value is " +missing);
	}

}
