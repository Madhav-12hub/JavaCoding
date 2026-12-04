package demoeclipse;

import java.util.Scanner;

public class FoodOrderingSystem {
	public static void main(String [] args) {
		
		System.out.println("=========Welcome to FoodOrderingSystem==============");	
		
		Scanner Sc=new Scanner(System.in);
		
		int totalBill=0;
		int val;
		String SP="";
		
		do {
		System.out.println("==========Check The Menu=========");
		System.out.println("1.Pizza				    	Rs.200");
		System.out.println("2.Burger					Rs.120");
		System.out.println("3.Biriyani					Rs.180");
		System.out.println("4.Noodles					Rs.100");
		
		System.out.println("Slect The Product.");
		val=Sc.nextInt();
		int price=0;
		String items="";
		
		
		switch(val){
		 case 1-> {
			 price=200;
			 items="Pizza";
		 }
		 case 2->{ price=120;
		 			items="Burger";
		 
		 }
		 case 3->
		 {
		 price=180;
		 items="Biriyani";
		 
		 }
		 case 4-> {
			 price=100;
			 items="Noodles";
		 }
		 default -> System.out.println("Product Not available"); 
		}
		 if (price > 0) {

             System.out.println("Enter the quantity:");
             int quantity = Sc.nextInt();

             if (quantity > 0) {

                 int itemTotal = price * quantity;

                 totalBill = totalBill + itemTotal;

                 System.out.println("\n========== Order Details ==========");
                 System.out.println("Selected Item : " + items);
                 System.out.println("Price         : Rs." + price);
                 System.out.println("Quantity      : " + quantity);
                 System.out.println("Item Total    : Rs." + itemTotal);
                 System.out.println("Current Bill  : Rs." + totalBill);

             } else {
                 System.out.println("Quantity must be greater than zero!");
             }
		 }
		 System.out.println("Wants To re Order");
		 SP=Sc.next();
		}while(SP.equalsIgnoreCase("Yes"));
		
	}

}
