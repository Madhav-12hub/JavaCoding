package loops;

public class EvenOddwithoutMod {
	public static void main(String [] args) {
		for(int i=1;i<=100;i++) {
			if((i&1)==0) {
				System.out.print(i + " ");
			}else {
				System.out.println("The Odd val");
			}
		}
	}

}
