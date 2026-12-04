package loops;

//print form 100 to and skip div by 7 and stop by 50
public class Reverse {
	public static void main(String [] args) {
		for(int i=100;i>=1;i--) {
			if(i==50) {
				break;
			}
			else if(i%7==0) {
				continue;
			}
			else {
				System.out.println(i);
			}
		}
		
	}

}
