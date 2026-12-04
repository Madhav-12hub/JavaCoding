package demoeclipse;

class solution{
	public int function(int n) {
		if(n==0) {
			return 0;
		}
		return n+function(n-1);
		
	}
}

public class Studentdemo {

	public static void main(String[] args) {
		
		int n=5;
		
		solution obj=new solution();
		System.out.println(obj.function(n));

	}

}
