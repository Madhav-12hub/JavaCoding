package demoeclipse;

public class TestConstructors {
	
	int sid;
	String name;
	
	TestConstructors(int sid, String name){
		this.sid=sid;
		this.name=name;
		
	}
	
	
	
	public static void main(String [] arg) {
		System.out.println("main method started!!");
		
//		TestConstructors obj=new TestConstructors();
//		obj.sid=100;
//		obj.name="Madhav";
//		obj.methods();
//		
		TestConstructors obj1=new TestConstructors(9,"madhuu");
		obj1.methods();
	
	}
	
	void methods() {
		System.out.println("the sid value " +sid);
		System.out.println("the name " +name);
		
	}

}
