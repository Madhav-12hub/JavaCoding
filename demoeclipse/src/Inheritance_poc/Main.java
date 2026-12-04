package Inheritance_poc;

import java.util.Scanner;

public class Main {
	public static void main(String [] args) {
		
		System.out.println("Welcome To FamilyBank!!!");
		
		PersonalLoan p1=new PersonalLoan();
		
		p1.getCustomerSalary();
		p1.getOccupationDetails();
		p1.getAge();
		p1.getCibilScore();
		p1.isAddharValid();
		p1.isPanValid();
		p1.isPhoneVallid();
		
		p1.CheckEmpOcc();
		p1.CalculateEligibleLoanAmount() ;
		p1.calculatePersonalLoanEMI();
		p1.printPersonalLoanBill();
		
		
		
		}
}
