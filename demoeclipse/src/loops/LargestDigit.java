package loops;

public class LargestDigit {

	public static void main(String[] args) {
		
		int value=58329;
		int Lardigit=0;
		
		while(value!=0) {
			int temp=value%10;			
			value=value/10;
			if(temp>Lardigit) {
				Lardigit=temp;
			}
		}
		
		System.out.println("The LargestDigit is " +Lardigit);

	}

}
