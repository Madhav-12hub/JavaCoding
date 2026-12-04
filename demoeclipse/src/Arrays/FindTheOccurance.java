package Arrays;

import java.util.Scanner;

public class FindTheOccurance {
	public static void main(String [] args) {
		
		int arr[]= {5,6,8,12,6,8,9,9,9,9,8,2,2,1,2,2,11,1,1};
		
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the value ");
		int val=Sc.nextInt();
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==val) {
				count++;
			}
		}
		System.out.println("The Count value is : " + count);
		
	}

}
