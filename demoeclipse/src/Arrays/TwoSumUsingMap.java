package Arrays;

import java.util.Arrays;
import java.util.HashMap;import java.util.Map;

public class TwoSumUsingMap {
	public static void main(String[] args) {
		int arr[] = { 2, 7, 11, 15 };
		int target = 9;
		
		int currentElement;

		HashMap<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {
			 currentElement=arr[i];
			 
			 int value=target-currentElement;
			 
			 if(map.containsKey(value)) {
		
				System.out.println(Arrays.asList(map.get(value),i));
			 }
			 
			 map.put(arr[i],i);
		}
	}
}
