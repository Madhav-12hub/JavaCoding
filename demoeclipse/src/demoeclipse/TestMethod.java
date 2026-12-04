package demoeclipse;

import java.util.Scanner;

class examples {
	static void AddTwoMethod(int a, int b) {
		System.out.println("addmethod " +(a+b));		
	}
	static boolean evenodd(int n) {
		if(n%2==0) {
			return true;
		}
		return false;
	}
	static void avgofnumbers(int a, int b) {
		int x=(a+b)/2;
		System.out.println("answer " + x);
	}
	
	static void MaxofTwonumbers(int a, int b) {
		int max=Math.max(a, b);
		System.out.println("the maxoftwonumbers " +max);
	}
	
	static void MaxofthreeNumbers(int a, int b, int c) {
		int maxofthree=Math.max(Math.max(a,b),c);
		System.out.println("the maxof3numnbvers " +maxofthree);
	}
	
	static void square(int a) {
		System.out.println("the square " +a*a);
	}
	static void cube(int a) {
		System.out.println("the cube value " +a*a*a);
	}
	
	static void simpleinterst(double p, double r, double t) {
		double simp= (p*r*t)/100;
		System.out.println("the simpleinterstvlaue " +simp);
	}
	
	static void convCtoF(double c) {
		double value=(c*9/5)+35;
		System.out.println("the conversion vlaues from C to F " +value);
	}
}
public class TestMethod {
	public static void main(String [] args) {
		
		examples.AddTwoMethod(20, 30);
		System.out.println(examples.evenodd(34));
		examples.avgofnumbers(24,12);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values for maxof two numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		examples.MaxofTwonumbers(a,  b);
		

		System.out.println("Enter the values for maxof three numbers");
		int c=sc.nextInt();
		int d=sc.nextInt();
		int e=sc.nextInt();
		examples.MaxofthreeNumbers(c,d,e);
		
		
		
		examples.square(32);
		
		examples.cube(4);
		
		examples.simpleinterst(55000,1.55,20);
		examples.convCtoF(25);	
		
	}

}
