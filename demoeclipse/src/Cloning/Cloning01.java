package Cloning;

class Employe implements Cloneable {
	int id;
	String name;
	int age;
	Adress ad;
	public Employe(int id, String name, int age, Adress ad) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.ad = ad;
	}
	
	public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
	
}

class Adress{
	String city;

	public Adress(String city) {
		super();
		this.city = city;
	}	
}

public class Cloning01 {
	public static void main(String [] args) throws CloneNotSupportedException  {
		Adress ad=new Adress("Hyderabad");
		
		Employe e1=new Employe(101,"Madhav",19,ad);
		
		Employe e2= (Employe)e1.clone();	
		
		System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(e1.age);
		System.out.println(e1.ad.city);
		
		
		
		System.out.println("*******************************************");
		
		e1.ad.city="Australia";
		
		System.out.println(e1.ad.city);
		System.out.println(e2.ad.city);
		
	}

}
