package Default;


interface Vehicle{
	void start();
	
	 default void stop() {
		 System.out.println("Lets Goooo.....");
	 }
}

class Car implements Vehicle{
	public void start() {
		System.out.println("Car is starting...");
		}

	
}
class Bike implements Vehicle{
	public void start() {
		System.out.println("Bike is Staring....");
	}
}

public class DefaultMethod {
	public static void main(String [] args) {
		
		System.out.println("Main Method Started....");
		
		Car c=new Car();
		Bike B=new Bike();
		c.start();
		c.stop();
		
		B.start();
		
	}

}
