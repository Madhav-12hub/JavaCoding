package Default;

interface Payments {

	void pay(double money);
	
	// default method
	
	default void paymentStatus() {
		System.out.println("Payment is Procesing....");
	}
	
	// static meythods
	
//	static void paymentInfo() {
//		System.out.println("Pay Has SuccesssFully Completed.");
//	}
	
}

class GooglePay implements Payments{
	
	public void pay(double money) {
		System.out.println("This Account Has recived " + money + " From GGogle Pay");	
	}
}

class PhonePay implements Payments{
	public void pay(double money) {
		System.out.println("This Account Has recived " + money + " From PhonePay");	
	}
	

	static void paymentInfo() {
		System.out.println("Pay Has SuccesssFully Completed.");
	}
	
}


public class StaticMethods {
	
	public static void main(String [] args) {
		

		
		GooglePay Gp= new GooglePay();
		Gp.paymentStatus();
		Gp.pay(500);
		//Payments.paymentInfo();
	}

}
