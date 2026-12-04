package demoeclipse;

import java.util.Scanner;

public class SmartShoppingCart {
	public static void main(String [] args) {
		
		
		Scanner Sc=new Scanner(System.in);
		System.out.println("========Smart Shopping Cart==========");
		
		int totalBill=0;
		int val;
		
		do {
		System.out.println("1 View Products");
		System.out.println("2 Add Products to Cart");
		System.out.println("3 View Total Bill");
		System.out.println("4 Checkout");
		System.out.println("5 Exit");
		
		
		System.out.println("Enter Your Choice :");
		val=Sc.nextInt();
		
		if(val==1) {
			System.out.println("The Available Products are...");
			
			System.out.println("1. HeadPhones			-Rs. 2000");
			System.out.println("2. UsB Cable			-Rs. 200");
			System.out.println("3. KeyBoard				-Rs. 1500");
			System.out.println("4. ChargerHolder		-Rs. 1820");
			System.out.println("5. PhoneBatter			-Rs. 2500");
			System.out.println("6. SmartPhone Display	-Rs. 100");
			System.out.println("7. PowerBank			-Rs. 3200");
			
			
			
		}else if(val==2) {
			
			
			System.out.println("Enter The ProductID : ");
			int productId=Sc.nextInt();
			System.out.println("Enter The Quantity: ");
			int quantity=Sc.nextInt();
			
			int price=0;
			
			switch(productId) {
				case 1 -> price=2000;
				case 2-> price=200;
				case 3 -> price=1500;
				case 4-> price=1820;
				case 5 -> price=2500;
				case 6-> price=100;
				case 7-> price=3200;
				default-> System.out.println("Invalid ProductId");
				
			}
			
			if(productId <1 && productId >7){
				System.out.println("Enter the vaild product Id");
				

			}
			else if(productId <=0) {
				System.out.println("Quantity must be greater than 0.");
			}else {
		
				int totalIteams=price*quantity;
				totalBill+=totalIteams;
				
				System.out.println("The TotalBill :" +totalIteams);
				System.out.println("Product added successfully!");
				System.out.println("Current Total Bill: Rs. " + totalBill);
				
			}
			
		}else if(val==3) {
			System.out.println("The Total Bill : " +totalBill);
			
			
		}else if(val==4) {
			System.out.println("==========Checkout============");
			System.out.println("Your Final Bill: Rs. " + totalBill);
            System.out.println("Thank you for shopping!");
            
            
		}else if(val==5) {
			System.out.println("Thankyou for Shopping Plz Wisitagain");
		}
		else {
			System.out.println("Invalid menu choice! Please select 1-5.");
		}
	}while(val !=4 && val !=5);
		System.out.println("=================================================================");
	}

}
