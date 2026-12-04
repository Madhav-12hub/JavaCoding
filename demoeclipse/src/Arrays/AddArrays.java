package Arrays;

import java.util.Arrays;

public class AddArrays {

	public static void main(String[] args) {
		
		int [] a= {2,4,5,6};
		
		int [] b= {10,20,30,40};
		
		int [] c=new int [a.length];
		
		for(int i=0;i<a.length;i++) {
			c[i]=a[i]+b[i];
		}
		
		
		System.out.println(Arrays.toString(c));
		// TODO Auto-generated method stub

	}

}
