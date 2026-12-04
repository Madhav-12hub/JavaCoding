package demoeclipse;

public class Test {
	void calculate(Object a) {
		System.out.println("Object");	
		}
	void calculate(Number a) {
		System.out.println("Number");
		
	}
	void calculate(int a) {
		System.out.println("Integer");
	}
	
	public static void main(String [] args) {
		Test obj=new Test();
		obj.calculate(10);
		obj.calculate(10.5);
		obj.calculate("java");
	}

}
