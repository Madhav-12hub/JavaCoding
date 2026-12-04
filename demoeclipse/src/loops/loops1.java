package loops;

import java.util.Scanner;

public class loops1 {
	public static void main(String [] args) {
		

//	for(int i=1; i<=20; i++) {
//		System.out.print(i + " ");
//		
//	}
		
//	for(int i=1;i<=50;i++) {
//		if(i%2==0) {
//			System.out.print(i + " ");
//		}
//	

		System.out.println("ENter the values");
		Scanner Sc=new Scanner(System.in);
		int n=Sc.nextInt();
		
		for(int i=1 ;i<=n;i++) {
			if(i%3==0 && i%5==0) {
				System.out.print(i + " ");
			}
		}
		
		
	}

}
