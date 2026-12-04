package CoreJava;

public class StaticVsInstance {
	
	
	void function() {
		System.out.println("Helllo Method!!!");
	}
	
	public static void method() {
		System.out.println("Hello Static Method!!");
	}
	public static void main(String[] args) {
		System.out.println("Main Method Started!!!");
		
		//StaticVsInstance obj=new StaticVsInstance();
		
		System.out.println("Main Method Ended");
		method();
		
		
	}

}
