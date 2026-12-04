package demoeclipse;

public class BankAccount {
	int accountNumber;
	String customerName;
	String accountType;
	double balance;
	
	BankAccount(int accountNumber,String customerName,String accountType,double balance){
		this.accountNumber=accountNumber;
		this.customerName=customerName;
		this.accountType=accountType;
		this.balance=balance;
	}
	

	public static void main(String[] args) {
		BankAccount obj1=new BankAccount(100001,"Madhav","Saving",5000);
		obj1.display();
		BankAccount obj2=new BankAccount(100002,"Vishnu","Saving",1000);
		obj2.display();
		BankAccount obj3=new BankAccount(100003,"Avinash","Saving",6000);
		obj3.display();
		BankAccount obj4=new BankAccount(100004,"Raju","Saving",8000);
		obj4.display();
		BankAccount obj5=new BankAccount(100005,"Karan","Saving",12000);
		obj5.display();
		// TODO Auto-generated method s
	}
	void display() {
		System.out.println("**********************************");
		System.out.println("The Account Number :" +accountNumber);
		System.out.println("The Account Number :" +customerName);
		System.out.println("The Account Number :" +accountType);
		System.out.println("The Account Number :" +balance);	

		
	}
	

}
