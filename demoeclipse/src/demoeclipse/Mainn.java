package demoeclipse;

public class Mainn {
	public static void main(String [] args) {
		int [] a= {1,2,3};
		int [] b=a;
		b[0]=100;
		b=new int[] {4,5,6};
		b[1]=500;
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(b[1]);
		
	}

}
