package CaseStudy;

public class UPIPayment extends Payment {

	@Override
	void makepayments() {
		System.out.println("Making payments Via Upipaymenths throught SBI");
	}
	
	public void paymentsDetails() {
		System.out.println("-------------------------------");
		System.out.println("        SBI UPI Payment Done       ");
		System.out.println("-------------------------------");
	}

}
