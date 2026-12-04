package demoeclipse;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the value");
		int val=Sc.nextInt();
		
		
		int neo=val*val;
		int result=0;
		
		while(neo !=0) {
			result=result+neo%10;
			neo=neo/10;
		}
		if(result==val) {
			System.out.println("The Given number is neo");
		}else {
			System.out.println("The Given number is not given number");
		}

	}

}
