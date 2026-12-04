
class value{
	
	static int x=10;
	static void main() {
		System.out.println("Suresh");
	}
	
}

class value2 extends value{
	int x=20;
	void mainn() {
		System.out.println("Hello " +x);
	}
}
public class staticfile {
	public static void main(String [] args) {
		
		value2 obj=new value2();
		obj.mainn();
		
		
	}

}
