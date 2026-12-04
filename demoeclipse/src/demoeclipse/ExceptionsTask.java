package demoeclipse;

import java.util.Scanner;

public class ExceptionsTask {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the val1");
		String val1 = sc.next();
		System.out.println("Enter the val2");
		String val2 = sc.next();

		try {
			int a = Integer.parseInt(val1);
			int b = Integer.parseInt(val2);
			System.out.println(a / b);
		} catch (ArithmeticException e) {
			e.printStackTrace();
		} catch(NumberFormatException e2) {
			e2.printStackTrace();
			System.out.println(e2.getMessage());
		}finally {
			System.out.println("Done -1");
		}

		try {
			int arr[] = { 1, 2, 3, 5, 6, 8 };
			System.out.println("Enter the index value");
			int index = sc.nextInt();
			System.out.println(arr[index]);
		} catch (ArrayIndexOutOfBoundsException e1) {
			e1.printStackTrace();
		}

	}

}
