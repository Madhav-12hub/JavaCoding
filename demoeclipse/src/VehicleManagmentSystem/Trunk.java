package VehicleManagmentSystem;

public class Trunk implements Vehicle {

	@Override
	public void StartEngine() {
		String vehicleName="Ashoklelen";
		String fuelType="Desile";
		int engineCapacity=2000;
		System.out.println("The Vehicle Name is : " +vehicleName);
		System.out.println("The Fule Type is :  " +fuelType);
		System.out.println("The EngineCapacity : " +engineCapacity);
	}

	@Override
	public void stopEngine() {
		System.out.println("The Engine is stopped...");	
		
	}

	@Override
	public void startRide() {
		String location="Bihar";
		String destination="Lucknow";
		int kilometers=500;
		
		System.out.println("The Starting loacation is From : " +location);
		System.out.println("The Starting loacation is From : " +destination);
		System.out.println("The Kilometers is " +kilometers);
	}

	@Override
	public void stopRide() {
		System.out.println("The Ride is Stoppedd...");
		
	}

}
