package demoeclipse;

import java.util.ArrayList;
import java.util.List;

public class PositiveNegative {

	public static void main(String[] args) {
		
		int [] arr= {-1,-8,-9,12,18,22,-45,26,14,-6,-32,-62,8,9};
		int posCount=0;
		int negCount=0;
		
		
		List<Integer> posVal=new ArrayList<>();
		List<Integer> negVal=new ArrayList<>();
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<0) {
				negVal.add(arr[i]);
				negCount++;
				
			}else if(arr[i]>0) {
				posVal.add(arr[i]);
				posCount++;
			}
		}

		System.out.println("The Positive Count : " +posCount);
		System.out.println("The Positive List  : " +posVal);
		
		
		System.out.println("The Negative Count : " +negCount);
		System.out.println("The Negative List  : " +negVal);
	}

}
