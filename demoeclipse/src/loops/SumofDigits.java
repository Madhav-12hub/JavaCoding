package loops;

import java.util.Scanner;

public class SumofDigits {
	public static void main(String [] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the values ");
		int val;
		int sum=0;
		for(int i=1;i<=5;i++) {
			val=Sc.nextInt();
			sum+=val;
		}
		System.out.println("The Sum :" +sum);
	}

}
