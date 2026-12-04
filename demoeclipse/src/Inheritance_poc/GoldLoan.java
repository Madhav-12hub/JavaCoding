package Inheritance_poc;

public class GoldLoan extends LoanImp {
	
	public void verifyGoldPurity() {
	    System.out.println("Testing the purity of pledged gold...");
	}

	public void calculateGoldWeight() {
	    System.out.println("Measuring the net weight of pledged gold...");
	}

	public void evaluateGoldMarketPrice() {
	    System.out.println("Evaluating the current market price of gold...");
	}

	public void calculateGoldLoanValue() {
	    System.out.println("Calculating eligible loan amount against pledged gold...");
	}

}
