package CaseStudy;

public class CreditCardPayment  extends Payment{

	@Override
	void makepayments() {
		System.out.println("Making Payment Via CredicardPayment");
	}
	
	public void CreditCardDetails() {
		System.out.println("-------------------------------");
		System.out.println("     CreditCard Payment Done   ");
		System.out.println("-------------------------------");
	
	}

}
