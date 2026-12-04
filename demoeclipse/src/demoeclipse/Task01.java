package demoeclipse;

import java.util.Scanner;

class Vehicle {
	String type;
	
	Vehicle(String type){
		this.type=type;
	}                              //p
}

class Car extends Vehicle {
	String brand;
	double price;
	
	Car(String type,String brand, double Price){
		super(type);                                   //c
		this.brand=brand;
		this.price=price; 											//p to bellow
	}

}
class ElectricCar extends Car{
	int BatteryCapicity;
//	
//	ElectricCar(){
//		System.out.println("madhav");
//	}
//	                                                                                                                // chd of above
	ElectricCar(String type,String brand,double price,int BC){
		super(type,brand,price);
		this.BatteryCapicity=BC;	
	}
	
	void Display() {
		System.out.println("The value " + type);
		System.out.println("The Brand " + brand );
		System.out.println("The price " + price);
		System.out.println("The Batterycapacity " +BatteryCapicity);
		
	}	
}

public class Task01 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Hello Madhav welcome Back!!!");
		System.out.println("Enter the type");
		String type=sc.next();
		System.out.println("Enter the Brand");
		String brand=sc.next();
		System.out.println("Enter the Price");
		double price=sc.nextDouble();
		System.out.println("Enter the Batterycapacity");
		int BC=sc.nextInt();
		
		ElectricCar obj=new ElectricCar(type,brand,price,BC);
		obj.Display();	
	}
	
	

}
