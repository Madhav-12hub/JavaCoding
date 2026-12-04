package JavaClasss;

import java.util.Scanner;

public class EvenOdd {
	public static void main(String [] args) {
		
		for(int i=1; i<=50;i++) {
			if(i%5==0 && i%3==0) {
				System.out.println("Fizz.. & Buzzz" + i);
				
			}else if(i%3==0) {
				System.out.println("Buzzz" + i);
			}else if(i%5==0 ) {
				System.out.println("Fizz.." +i);
			}
			else {
				System.out.println("Invalid.");
			}
		}
	}

}
