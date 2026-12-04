package loops;

public class Palindrome {
	public static void main(String [] age) {
		
		int val=121;
		int rev=0;
		int original=val;
		while(val!=0) {
			
			int temp=val%10;
			rev=rev*10+temp;
			val=val/10;
			
		}
		if(original==rev) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
		
	}

}
