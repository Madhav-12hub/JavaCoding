package demoeclipse;

import java.util.Scanner;

public class Customer_mobilebill {
	
	String MobileModel;
	int quantity;
	double price;
	double delivercharge;
	double mobilecost;
	double finalbill;
	
	
	// 1st
	Customer_mobilebill(){
		this("unknow");
		
	}
	Customer_mobilebill(String Mobilemodel){
		this(Mobilemodel,1);
	}
	Customer_mobilebill(String Mobilemodel,int quantity){
		this(Mobilemodel,quantity,0);
	}
	Customer_mobilebill(String Mobilemodel,int quantity,double price){
		this(Mobilemodel,quantity,price,0);
	}
	
	Customer_mobilebill(String MobileModel,int quantity,double price,double delivercharge){
		this.MobileModel=MobileModel;
		this.quantity=quantity;
		this.price=price;
		this.delivercharge=delivercharge;
		
		mobilecost=price * quantity;
		finalbill=mobilecost+delivercharge;
			
	}
	void display() {
		System.out.println("The MobileModel : " +MobileModel);
		
		System.out.println("The Quantity : " +quantity);
		
		System.out.println("The Price : " +price);
		
		System.out.println("The Delivery : " +delivercharge);
		
		System.out.println("The mobilecost : " +mobilecost);
		
		System.out.println("The finalbill : " +finalbill);
		
	}
	
	
	

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);

		
		System.out.println("Enter the model");
		String model=sc.next();
		
		System.out.println("Enter the quantity");
		int quantity=sc.nextInt();
		
		System.out.println("Enter the price");
		double price=sc.nextDouble();
		
		System.out.println("Enter the deliverchages");
		double delivercharge=sc.nextDouble();
		
		
		Customer_mobilebill obj=new Customer_mobilebill( model, quantity, price, delivercharge);
		obj.display();
		
		
		
		

	}

}
