
public class StaticCalls {

	/*
	 * // we can call static methods inside static methods public static void
	 * method3() {
	 * 
	 * System.out.println("Method3 called...");
	 * 
	 * } // in instance method we can directly call static methods // void method2()
	 * { // // System.out.println("The Instance method Called."); // method1(); // }
	 * 
	 * // in static method we can call instance methods with object refernace.
	 * public static void method1() {
	 * 
	 * 
	 * StaticCalls obj = new StaticCalls();
	 * 
	 * obj.method2();
	 * 
	 * method3(); System.out.println("method1 static m called....."); }
	 */
	
	
	void method4() {
		method5();
		System.out.println("The method4 called");
	}
	
	void method5() {
		System.out.println("Method 5 is called");
	}
	
	
	

	public static void main(String[] args) {

		System.out.println("Main Method Statered.");

		StaticCalls obj= new StaticCalls();
		obj.method4();
		

		System.out.println("Main method ENded.");

	}
}
