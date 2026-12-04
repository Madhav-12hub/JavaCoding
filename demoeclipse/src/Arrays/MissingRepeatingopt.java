package Arrays;

import java.util.ArrayList;
import java.util.List;

public class MissingRepeatingopt {
	public static void main(String [] args) {
		int arr[]= {2,3,4,6,1,1};
		int n=arr.length;
		List<Long> list=new ArrayList<>();
		long Sn=(long)(n*(n+1))/2;
		long S2n=(long)(n*(n+1)*(2*n+1))/6;
		
		long S=0;
		long S2=0;
		
		for(int i=0;i<n;i++) {
			S+=arr[i];
			S2+= (long) arr[i]*arr[i];
		}
		
		long val1=S-Sn;
		long val2=S2-S2n;
		
		val2=val2/val1;
		
		long x=(val1+val2)/2;
		long y=x-val1;
		
		
		list.add(x);
		list.add(y);
		
		System.out.println(list);
		
		
	}

}
