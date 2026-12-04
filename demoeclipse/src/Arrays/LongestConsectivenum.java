package Arrays;

import java.util.Arrays;

public class LongestConsectivenum {
	public static void main(String [] args) {
		int arr[]= {1,1,1,2,2,2,3,3,4,100,100,101,101,102};
		
		int longest=1;
		int Last_small=Integer.MIN_VALUE;
		int countc=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]-1 == Last_small) {
				countc++;
				Last_small=arr[i];
			}
			else if(arr[i]!=Last_small) {
				countc=1;
				Last_small=arr[i];
			}
			
			longest=Math.max(longest, countc);
		}
		System.out.println(longest);
		
	}

}
