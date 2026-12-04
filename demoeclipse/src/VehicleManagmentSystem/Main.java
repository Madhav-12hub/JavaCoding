package VehicleManagmentSystem;

public class Main {
	public static void main(String [] args) {
		Vehicle obj=new Car();
		obj.StartEngine();
		obj.stopEngine();
		obj.stopEngine();
		obj.startRide();
		
		
		Vehicle obj2=new Bike();
		obj2.StartEngine();
		obj2.stopEngine();
		obj2.startRide();
		obj2.stopEngine();
		
		
		Vehicle obj3=new Trunk();
		obj3.StartEngine();
		obj3.stopEngine();
		obj3.startRide();
		
		
	}

}
