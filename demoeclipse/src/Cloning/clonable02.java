package Cloning;

class Student implements Cloneable{
	int Sid;
	String name;
	int Age;
	Adresss ad;
	public Student(int sid, String name, int age, Adresss ad) {
		super();
		Sid = sid;
		this.name = name;
		this.Age = age;
		this.ad = ad;
	}	
	
	@Override
    public Object clone() throws CloneNotSupportedException {
		
		Student ss=(Student)super.clone();
		
		ss.ad=new Adresss(this.ad.city);
		return ss;
		
		
	}

	
	
}
class Adresss{
	String city;

	public Adresss(String city) {
		super();
		this.city = city;
	}	
}

public class clonable02   {
	public static void main(String []args)throws CloneNotSupportedException {
		
		Adresss ad=new Adresss("Hyderabad");
		Student st=new Student(101,"Manish",22,ad);
		
		Student st1=(Student) st.clone();
		
		st1.ad.city = "Bangalore";
		
		System.out.println(st.ad.city);
		System.out.println(st1.ad.city);
		
		
	}

}
