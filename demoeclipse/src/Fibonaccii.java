import java.util.Scanner;

public class Fibonaccii {
	public static void main(String [] args) {
		
		Scanner Sc=new Scanner(System.in);
		int val=Sc.nextInt();
		int a=0;
		int b=1;
		
		System.out.print(a+ " " +b);
		
		for(int i=0;i<=val;i++) {
			int temp=a+b;
			System.out.print(" " +temp);
			a=b;
			b=temp;
		}
		
		
	}

}
