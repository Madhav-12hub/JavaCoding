package JavaClasss;

import java.util.Scanner;

public class Mutiplication {
	public static void main(String [] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the value");
		int n=Sc.nextInt();
		System.out.println("ENter the value");
		int a=Sc.nextInt();
		
		for(int i=1;i<=a;i++) {
			System.out.println(n + " X " + i +" = " +(n*i));
		}
	}
	

}
