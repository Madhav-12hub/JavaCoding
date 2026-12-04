package InheritanceTasks;

// cannot define a class with static but can use public , final and abstrct.
public class Vcube {
	public static void main(String[] args) {
		Laptop lap=new Laptop();
		Mobile mob=new Mobile();
		
		lap.setBrand("Hp");
		lap.setPrice(50000);
		
		lap.setRam(256);
		lap.setProcessor("Intel");
		
		
		// this is where we achieve abstraction and security it printed me the child implementation but not parent.
		Device lap2=new Laptop();
		lap2.displayDetails();
		
		
		mob.makeCall();
		mob.takePhoto();
		
	}
}
