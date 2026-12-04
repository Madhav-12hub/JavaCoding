package demoeclipse;

class Vehiclee {
	
	int speed;
	String name;

	void start() {
		System.out.println("The vehicles starts in the morning");
	}

	void stop() {
		System.out.println("The vehicles stops based on Requirments.");
	}
}

class Carr extends Vehiclee{
	
	void start() {
		System.out.println("The vehicle " + name + "starts at Speed " +speed);
	}
	
	void stop() {
		System.out.println("The vehicle " + name + "stopss at Speed " +speed);
	}

}

public class Inheritance01 {
	public static void main(String[] args) {
		
		Carr obj=new Carr();
		obj.speed=150;
		obj.name="skioda";
		obj.start();
		obj.stop();

	}

}
