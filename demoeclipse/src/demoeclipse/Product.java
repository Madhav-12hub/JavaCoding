package demoeclipse;

public class Product {
	int productId;
	String productName;
	double price;
	int quantity;
	double totalprice;
		
	Product(int product1, String productName,double price, int quantity){
		this.productId=product1;
		this.productName=productName;
		this.price=price;
		this.quantity=quantity;
	}
	Product(Product s){
		this.productId=s.productId;
		this.productName=s.productName;
		this.price=s.price;
		this.quantity=s.quantity;
		
}
	
	void calculate() {
		totalprice=price*quantity;// deepy copy// individual ga untdhii
		System.out.println("***************************************");
		System.out.println("Total price :" +totalprice);
		
	}

	public static void main(String[] args) {
		
		Product obj=new Product(01,"chairs",1250.0,2);
		obj.calculate();
		
		Product obj1=new Product(obj);
		obj1.productId=02;
		obj1.quantity=3;
		
		obj1.calculate();
		
		// TODO Auto-generated method stub

	}

}
