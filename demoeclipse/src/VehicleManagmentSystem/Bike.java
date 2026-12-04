package VehicleManagmentSystem;

public class Bike implements Vehicle {

	@Override
	public void StartEngine() {
		String vehicleName="Bajaj";
		int engineCapacity=1000;
		System.out.println("The Vehicle Name is : " +vehicleName);
		System.out.println("The EngineCapacity : " +engineCapacity);
	}

	@Override
	public void stopEngine() {
		System.out.println("The Engine is stopped...");	
	}

	@Override
	public void startRide() {
		String location="LbNagar";
		String destination="KPHB";
		int kilometers=40;
		System.out.println("The Starting loacation is From : " +location);
		System.out.println("The Starting loacation is From : " +destination);
		System.out.println("The Kilometers is " +kilometers);
		
		
	}

	@Override
	public void stopRide() {
		System.out.println("The Ride is Stoppedd...");
	}

}
