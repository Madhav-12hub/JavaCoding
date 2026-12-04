package demoeclipse;

import java.util.Scanner;

public class ElecctricBillInfo {
	public static void main(String [] args) {
		
		Scanner Sc=new Scanner(System.in);
		
		System.out.println("===================================================");
		System.out.println("            !!   Electric Bill Info    !!	       ");
		System.out.println("===================================================");
		
		System.out.println("ENTER THE CONNECTION TYPE");
		String ConnectType=Sc.next();
		
		System.out.println("Enter the units.");
		int units=Sc.nextInt();	
		
		int total_bill=0;
		String type="";
		int charges=0;
		
		
		switch(ConnectType) {
		
		
		case "Domastic"->{
			if(units <= 100) {
				type="Domastic";
				charges=2;
				total_bill=units*charges;
				
			}else if(units >300){
				type="Domastic";
				charges=3;
				total_bill=units*charges;	
			}
		}
		
		case "Commercial"->{
			
			if(units <=100) {
				type="Commercial";
				charges=4;
				total_bill=units*charges;
				
			}else if (units >100 && units <=300) {
				type="Commercial";
				charges=6;
				total_bill=units*charges;	
			}
			else if(units > 300) {
				type="Commercial";
				charges=8;
				total_bill=units*charges;
			}
		}
		default-> System.out.println("invalid Units");
		}
		
		
		System.out.println("===================================================");
		System.out.println("         !!   CheckOut Bill  !!	     ");
		System.out.println("===================================================");
		
		System.out.println("ConnectionType : " +type);
		System.out.println("units Consumed : " +units);
		System.out.println("Rate per Unit: " +charges);
		System.out.println("Total Electricity Bill : " +total_bill);	
	}

}
