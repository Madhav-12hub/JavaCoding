import java.util.Scanner;

public class Testmethods {
	static int balnace=1000;
	
	static void deposit(int depositeamount) {
		System.out.println("The Final Amount after Deposit " +(balnace+depositeamount));
		
	}
	static void withdraw(int withdrawamount) {
		System.out.println("The final Amount after withdraw " +(balnace- withdrawamount));
		
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the value 1 ");
		int depositeamount= sc.nextInt();
		deposit(depositeamount);
		
		System.out.println("Enter the value 2");
		int withdrawamount=sc.nextInt();
		withdraw(withdrawamount);

	}

}
