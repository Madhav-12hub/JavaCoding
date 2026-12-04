package demoeclipse;

public class Instance {
	
	int id;
	String name;
	double sal;
	
	Instance(int id,String name,double sal){
		this.id=id;
		this.name=name;
		this.sal=sal;
		
	}
	
	void Display() {
		System.out.println("the Id " +id);
		System.out.println("the Id " +name);
		System.out.println("the Id " +sal);
		
	}

	public static void main(String [] main) {
		Instance obj=new Instance(101,"Madhav",180000);
		obj.Display();
		
		
		
	}
	
}