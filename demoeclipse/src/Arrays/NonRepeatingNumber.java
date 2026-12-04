package Arrays;

import java.util.HashMap;
import java.util.Map;

public class NonRepeatingNumber {
	public static void main(String [] args) {
		int arr[]= {4, 5, 4, 2, 5, 7, 2};
		
		HashMap<Integer, Integer> map=new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0) +1);
		}
		
		for(Map.Entry<Integer,Integer> entry : map.entrySet()) {
			if(entry.getValue()==1) {
				
				System.out.println(entry.getKey());
			}
			
		}
		
	
	
	}

}
