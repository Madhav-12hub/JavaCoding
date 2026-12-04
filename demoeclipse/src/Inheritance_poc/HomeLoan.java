package Inheritance_poc;

public class HomeLoan extends LoanImp {
	
	void verifyProperty() {
		System.out.println("Do you have any property (Yes/No)");
		String veriyProperty=Sc.next();
		
		if(veriyProperty.equalsIgnoreCase("Yes")) {
			
			System.out.println("Enter the Property Details");
			
			int AreaDistnace=Sc.nextInt();
			
			 System.out.println("Property ownership verification successful.");
		}else {
			
			System.out.println("Property ownership documents are required.");
		}	
	}
	
	void calculateRegistartionCharges() {
		
		System.out.println("Enter the market Property value");
		double propertyValue=Sc.nextDouble();
		
		double registrationCharges=propertyValue * 0.98;
		
		 System.out.println("Estimated Registration Charges: " + registrationCharges);
		
	}
	
	void calculateDownPayment() {
		System.out.println("Enter total property value:");
		
		double propertyValue = Sc.nextDouble();
		
		double downPayment = propertyValue * 0.20;
		double loanAmount = propertyValue - downPayment;
		
		 System.out.println("Minimum Down Payment: " + downPayment);
	     System.out.println("Remaining Loan Amount: " + loanAmount);
		  
	}
	
	void verifyConstructionStatus() {

        System.out.println("Enter property status (Ready/UnderConstruction):");
        String status = Sc.next();

        if (status.equalsIgnoreCase("Ready")) {
            System.out.println("Property is ready for possession.");
        } else if (status.equalsIgnoreCase("UnderConstruction")) {
            System.out.println("Construction-linked loan disbursement evaluation required.");
        } else {
            System.out.println("Invalid property construction status.");
        }
    }

	
	
	void printHomeLoanBill() {

	    System.out.println("\n==========================================");
	    System.out.println("          HOME LOAN ASSESSMENT BILL       ");
	    System.out.println("==========================================");

	    System.out.println("Customer Salary       : " + getCustomerSalary());

	    System.out.println("Property Market Value : ");
	    double propertyValue = Sc.nextDouble();

	    double downPayment = propertyValue * 0.20;
	    double loanAmount = propertyValue - downPayment;
	    double registrationCharges = propertyValue * 0.07;

	    System.out.println("------------------------------------------");
	    System.out.println("Property Value        : Rs." + propertyValue);
	    System.out.println("Down Payment (20%)    : Rs." + downPayment);
	    System.out.println("Registration Charges  : Rs." + registrationCharges);
	    System.out.println("Eligible Loan Amount  : Rs." + loanAmount);
	    System.out.println("------------------------------------------");

	    System.out.println("Total Initial Payment : Rs." +
	            (downPayment + registrationCharges));

	    System.out.println("==========================================");
	    System.out.println("    THANK YOU FOR CHOOSING OUR BANK!      ");
	    System.out.println("==========================================");
	}
	
	

}
