package demoeclipse;

public class BankAccount01 {
	
	int accountNumber;
	String accountHolderName;
	double balance;
	String branch;
	
	BankAccount01(int accountNumber,String accountHolderName,double balance,String branch){
		this.accountNumber=accountNumber;
		this.accountHolderName=accountHolderName;
		this.balance=balance;
		this.branch=branch;
	}
	
	BankAccount01(BankAccount01 s){
		this.accountNumber=s.accountNumber;
		this.accountHolderName=s.accountHolderName;
		this.balance=s.balance;
		this.branch=s.branch;
		
		
	}
	
	void display() {
		
		System.out.println("***************************************");
		System.out.println("The accountNumber : " +accountNumber);
		System.out.println("The accountNumber : " +accountHolderName);
		System.out.println("The accountNumber : " +balance);
		System.out.println("The accountNumber : " +branch);
		
	}
	

	public static void main(String[] args) {
		BankAccount01 obj=new BankAccount01(101,"Madhav",1200.0,"sbi");
		obj.display();
		BankAccount01 obj2=new BankAccount01(obj);
		obj2.branch="icic";
		obj2.balance=13000.0;
		obj2.display();
		
		

	}

}
