package CaseStudy;

public class Main {
	public static void main(String [] args) {
		
		Payment obj1=new UPIPayment();
		obj1.displayMessage();
		obj1.makepayments();
		
		
		//downCasting//
		((UPIPayment) obj1).paymentsDetails();
		
		CreditCardPayment obj2=new CreditCardPayment();
		obj2.displayMessage();
		obj2.makepayments();
		obj2.CreditCardDetails();
		
		
		NetBankingPayment obj3=new NetBankingPayment();
		obj3.displayMessage();
		obj3.makepayments();
		obj3.diplayNetBankingDetails();
	}

}
