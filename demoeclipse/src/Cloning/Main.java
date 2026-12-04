package Cloning;

class Employee{
	int id;
	String name;
	double salary;
	
	
}
public class Main {
	public static void main(String [] args) {
		
		Employee e1=new Employee();
		e1.id=101;
		e1.name="Madhav";
		e1.salary=3000.0;
		
		Employee e2=e1;
		
		System.out.println(e1.name);
		
		System.out.println(e2.name);
		
		e2.name="Rahul";
		
		System.out.println("after Changing");
		
		System.out.println(e1.name);
		
		System.out.println(e2.name);
		
		
		
		
		
	}

}
