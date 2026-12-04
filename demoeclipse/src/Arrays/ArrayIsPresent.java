package Arrays;

import java.util.Scanner;

public class ArrayIsPresent {
	public static void main(String [] args) {
		Scanner Sc=new Scanner(System.in);
		
		
		int [] arr= {12,22,44,65,23,102,98,57};
		
		System.out.println("Enter the Key value");
		int key=Sc.nextInt();
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				System.out.println("The value is presnt : " +arr[i]);
				break;
			}
		}
	}

}
