package Inheritance_poc;

import java.util.Scanner;

public class LoanImp {
	
	Scanner Sc=new Scanner(System.in);
	
	
	double getCustomerSalary() {
		System.out.println("Enter the salary");
		double salary=Sc.nextDouble();
		return salary;
		
	}
	
	String getOccupationDetails() {
		System.out.println("Enter Your Occupation.");
		String Occupation=Sc.next();
		return Occupation;
			
	}
	
	int getAge() {
		System.out.println("Enter your Age");
		int age=Sc.nextInt();
		return age;
	}
	
	int getCibilScore() {
		System.out.println("Enter you CibilScore");
		int cibil=Sc.nextInt();
		return cibil;
	}
	
	double getRoI() {
		double rateOfIntrest=20.0;
		
		int cibil=getCibilScore();
		
		if(cibil >900 || cibil < 300) {
			System.out.println("You Are Not Eligible for the loan! SOrry Try Again.");
		}
		else if(cibil >=750 && cibil <= 900) {
			System.out.println("You Have Excellent Cibil Score!!");
			rateOfIntrest= rateOfIntrest-11.0; //9%
		}
		else if (cibil >=650 && cibil <= 749) {
			System.out.println("You Have Good Cibil Score!!");
			rateOfIntrest=rateOfIntrest-12.0; //10%
		}
		else if(cibil >550 && cibil <= 649) {
			System.out.println("You Have Fair/Average Cibil Score!!");
			rateOfIntrest=rateOfIntrest-13.0;//11%
			
		}else if(cibil >300 && cibil <= 549) {
			System.out.println("You Have Poor Cibil Score!!");
			rateOfIntrest=rateOfIntrest-15.0;//13%
		}
		return rateOfIntrest;
	}
	
	boolean isAddharValid() {
		boolean isvalid=false;
		
		System.out.println("Enter Your Addhar Card Number.");
		String addharNumb=Sc.next();
		
		isvalid=addharNumb.matches("[2-9]{1}[0-9]{11}");
		return isvalid;
		
	}
	
	boolean isPanValid() {
		boolean isvalid=false;
		
		System.out.println("Enter your Pan Card Number.");
		String panNumb=Sc.next();
		
		isvalid=panNumb.matches("[a-z/A-Z]{5}[0-9]{4}[a-z/A-Z]");
		
		return isvalid;
	}
	
	boolean isPhoneVallid() {
		boolean isvalid=false;
		
		System.out.println("Enter Your Phn Number.");
		String phnNumb=Sc.next();
		
		isvalid=phnNumb.matches("[6-9]{1}[0-9]");
		
		return isvalid;	
	}
	
	
}
