package Bankprojservlet;

public class Swapnumber {

	public static void main(String[] args) {
		
		int a=5;
		int b=6;
		
		
		// with temp
//		int temp=a;
//		a=b;
//		b=temp;
//		System.out.println("The value a is " +a);
//		System.out.println("The value b is " +b);

		
       // with xor 
//		a= a^b;
//		b=a^b;
//		a=b^a; 
//		System.out.println("The value a is " +a);
//		System.out.println("The value b is " +b);
		
		
	// without temp
		
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("The value a is " +a);
		System.out.println("The value b is " +b);
		
		
		

	}

}
