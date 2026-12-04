package InheritanceTasks;

public class Mobile extends Device {

	String camera;
	int Battery;

	public String getCamera() {
		return camera;
	}

	public void setCamera(String camera) {
		this.camera = camera;
	}

	public int getBattery() {
		return Battery;
	}

	public void setBattery(int battery) {
		Battery = battery;
	}

	void makeCall() {
		System.out.println("Makking a Call ..!");
	}
	
	void takePhoto() {
		System.out.println("Take Photo with : " + camera);
	}

}
