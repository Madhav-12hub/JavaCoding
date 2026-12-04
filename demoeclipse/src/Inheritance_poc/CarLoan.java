package Inheritance_poc;

public class CarLoan extends LoanImp {
	
	public void verifyVehicleDetails() {
	    System.out.println("🚘 Verifying vehicle manufacturer, model and registration details...");
	}

	public void evaluateVehicleMarketValue() {
	    System.out.println("🚗 Evaluating the current market value of the selected vehicle...");
	}

	public void calculateVehicleDepreciation() {
	    System.out.println("📉  Calculating vehicle depreciation based on age and usage...");
	}

	public void verifyVehicleInsurance() {
	    System.out.println("🛡️ Validating vehicle insurance coverage and policy details...");
	}

	public void approveVehicleLoan() {
	    System.out.println("✅ Processing car loan approval based on vehicle valuation and customer eligibility...");
	}

}
