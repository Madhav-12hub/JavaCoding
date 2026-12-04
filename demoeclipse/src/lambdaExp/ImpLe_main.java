package lambdaExp;


// way of implemnting functionl interface;
interface Employee{
	 public String getName();
}

public class ImpLe_main {
	public static void main(String [] args) {
		Employee e = ()-> "Software Employeee";
		System.out.println(e.getName());
		
		Employee er=()-> "Data Engineer";
			System.out.println(er.getName());
		;
		
	}

}
