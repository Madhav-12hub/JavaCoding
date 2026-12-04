package CaseStudy;

public class NetBankingPayment extends Payment {

	@Override
	void makepayments() {
		System.out.println("Making payment Via NetBanking");
		
	}
	
	public void diplayNetBankingDetails() {
		System.out.println("-------------------------------");
		System.out.println("     NetBanking Payment Done   ");
		System.out.println("-------------------------------");
	}

}
