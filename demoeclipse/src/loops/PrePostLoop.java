package loops;

public class PrePostLoop {

	public static void main(String[] args) {
//		int a=6;
//		int b=7;
//		int c=a++ + b++;
//		System.out.println(c);
//		System.out.println(a);
//		System.out.println(b);

		//1
//		int i=15;
//		int result=i-- + ++i + i++ + --i + i-- + ++i; // 14 +15  +16+ 15 + 14 + 15
//		System.out.println(result);
//		System.out.println(i);
		
		//
		int i=10;
		int result1=i++ + ++i + i-- + --i + i++; // 11+12+11+10+11=55
		System.out.println(result1);
		
	}

}
