package loops;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String [] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values");
		int val=sc.nextInt();
		int rev=0;
		
		while(val!=0) {
			int temp=val%10;
			rev=rev*10+temp;
			val=val/10;
		}
		System.out.println("The Reverse list is :" +rev);
		
		if(val==rev) {
			System.out.println("The Original numnber is same as rev");
		}
		
	}

}
