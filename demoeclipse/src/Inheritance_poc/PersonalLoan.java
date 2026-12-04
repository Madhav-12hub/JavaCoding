package Inheritance_poc;

public class PersonalLoan extends LoanImp {

	void CheckEmpOcc() {
		String occupation = getOccupationDetails();

		if (occupation.equalsIgnoreCase("Employe")) {
			
			System.out.println("Employment Status: Stable.");
			
			System.out.println("Eligible for salaried personal loan assessment.");
			
		} else if (occupation.equalsIgnoreCase("Business")) {
			
			System.out.println("Employment Status: Self-Employed.");
			
			System.out.println("Business income verification is required.");
			
		}else {
			
			System.out.println("Occupation does not meet the loan criteria.");
		}
	}
	
	void CalculateEligibleLoanAmount() {
		double salary=getCustomerSalary();
		
		if(salary >= 80000) {
			System.out.println("Maximum Eligible Loan Amount: " + salary * 30);
		}
		else if(salary >=50000 && salary <= 79000) {
			 System.out.println("Maximum Eligible Loan Amount: " + salary * 20);
		}
		else if(salary>= 30000 && salary <=49000) {
			 System.out.println("Maximum Eligible Loan Amount: " + salary * 10);
		}
		else if(salary >=18000 && salary <= 29000) {
			 System.out.println("Maximum Eligible Loan Amount: " + salary * 8);
		}
		else {
			System.out.println("Insufficient salary for personal loan.");
		}
	}
	
	
	void calculatePersonalLoanEMI() {
		
		System.out.println("Enter loan amount:");
        double principal = Sc.nextDouble();
        
        System.out.println("Enter loan tenure in months:");
        int months = Sc.nextInt();
        
        double roi = getRoI();
        double monthlyROI = roi / (12 * 100);
        
        double emi=(principal * monthlyROI * Math.pow(1+ monthlyROI, months)) / (Math.pow(1+ monthlyROI, months)-1);
        
        System.out.println("Personal Loan EMI: " + emi + " For " +months);
		
	}
	
	
	void printPersonalLoanBill() {

	    System.out.println("\n==============================================");
	    System.out.println("          PERSONAL LOAN ASSESSMENT BILL       ");
	    System.out.println("==============================================");

	    String occupation = getOccupationDetails();
	    double salary = getCustomerSalary();
	    int age = getAge();
	    int cibil = getCibilScore();

	    double roi = getRoI();

	    System.out.println("----------------------------------------------");
	    System.out.println("           CUSTOMER INFORMATION              ");
	    System.out.println("----------------------------------------------");

	    System.out.println("Occupation       : " + occupation);
	    System.out.println("Monthly Salary   : Rs." + salary);
	    System.out.println("Customer Age     : " + age);
	    System.out.println("CIBIL Score      : " + cibil);

	    System.out.println("----------------------------------------------");
	    System.out.println("           LOAN DETAILS                      ");
	    System.out.println("----------------------------------------------");

	    System.out.println("Annual ROI       : " + roi + "%");

	    System.out.println("Enter Requested Loan Amount:");
	    double principal = Sc.nextDouble();

	    System.out.println("Enter Loan Tenure (Months):");
	    int months = Sc.nextInt();

	    double monthlyROI = roi / (12 * 100);

	    double emi = (principal * monthlyROI *
	            Math.pow(1 + monthlyROI, months)) /
	            (Math.pow(1 + monthlyROI, months) - 1);

	    System.out.println("----------------------------------------------");
	    System.out.println("Requested Amount : Rs." + principal);
	    System.out.println("Loan Tenure      : " + months + " Months");
	    System.out.printf("Monthly EMI      : Rs.%.2f%n", emi);

	    System.out.printf("Total Repayment  : Rs.%.2f%n", emi * months);

	    System.out.printf("Total Interest   : Rs.%.2f%n",
	            (emi * months) - principal);

	    System.out.println("==============================================");
	    System.out.println("       THANK YOU FOR CHOOSING OUR BANK       ");
	    System.out.println("==============================================");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	

}
