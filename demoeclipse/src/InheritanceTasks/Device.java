package InheritanceTasks;

public class Device {
	
	private String brand;
	private double price;
	
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	void displayDetails(){
		System.out.println("The Device Brand : " +getBrand());
		System.out.println("The Device Price : " +getPrice());
		
	}
	

}
