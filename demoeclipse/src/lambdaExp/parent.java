package lambdaExp;

interface value{
	
	default void sayHello() {
		System.out.println("Hello");
	}
	
}

class value2 implements value{
		
	public void sayHello() {
		System.out.println("Hello my dear");
	}
}

public class parent {
	public static void main(String[] args) {
	value obj=new value2();
	obj.sayHello();
	}
}
