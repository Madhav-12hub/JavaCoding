package demoeclipse;

import java.util.Random;
import java.util.Scanner;

public class RandomNumberGame {
	public static void main(String [] ans) {
		
		
		String cnt="";
		
		do {
			
			Random rs=new Random();
			int guess=rs.nextInt(10+1);
			
			Scanner Sc=new Scanner(System.in);
			int test;
			
			
		for(int i=0;i<3;i++) {
			System.out.println("Enter the value");
			test=Sc.nextInt();
			if(test>guess) {
				System.out.println("To High Tey Again!!");
			}else if(test<guess) {
				System.out.println("To Low Try Again!!");
			}else if(test==guess) {
				System.out.println("Congrats!! you won...");
				break;
			
			}else {
				System.out.println("Invalid");
			}
			
			
			if(i==2) {
				System.out.println("Game over");
			}
		}
		System.out.println("Do you want to continue the Game (yes/no)");
		cnt=Sc.next();
		
		}while(cnt.equalsIgnoreCase("yes"));
	}

}
