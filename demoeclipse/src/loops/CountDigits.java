package loops;

import java.util.Scanner;

public class CountDigits {
	public static void main(String [] args) {
		
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the values");
		int val=Sc.nextInt();
		int count=0;
		
		while(val!=0) {
			int dig=val%10;
			count++;
			val=val/10;
		}
		System.out.println(+count);
		
	}

}
