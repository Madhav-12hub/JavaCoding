package demoeclipse;

import java.util.ArrayList;
import java.util.List;

public class CountEvenOdd {

	public static void main(String[] args) {
		
		int [] arr= {2,5,8,9,6,7,2,3,4,12,18,21,65};
		
		List<Integer> Evnval=new ArrayList<>();
		List<Integer> Oddval=new ArrayList<>();
		
		int Evencount=0;
		int Oddcount=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				Evencount++;
				Evnval.add(arr[i]);
				
			}else if(arr[i]%2!=0) {
				Oddcount++;
				Oddval.add(arr[i]);
				
			}
		}
		
		System.out.println("The Even Count is : " +Evencount);
		System.out.println("The Odd Count is : " +Oddcount);

		
		System.out.println(Evnval);
		System.out.println(Oddval);
	}

}
