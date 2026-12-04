package loops;

public class Amstrong {
	public static void main(String [] args) {
		int val =153;
		int original=val;
		int amg=0;
		
		while(val!=0) {
			
			int temp=val%10;
			amg=amg+(temp * temp * temp);
			val=val/10;
			
		}
		if(original==amg) {
			System.out.println("Amstrong value");
		}
		else{
			System.out.println("Not Amstrong Value");
		}
	}

}
