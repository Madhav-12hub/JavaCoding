package DSA;

import java.util.HashMap;

class Solution{
	public int countArray(int [] arr, int k) {
		HashMap<Integer, Integer> map=new HashMap<>();
		int xr=0;
		int count=0;
		map.put(0,1);
		for(int i=0;i<arr.length;i++) {
			xr=xr^arr[i];
			int x=xr^k;
			if(map.containsKey(x)) {
				count+=map.get(x);
			}
			map.put(xr, map.getOrDefault(xr, 0)+1);
			
		}
		return count;	
	}
}

public class CountSubArrayWithXOR {
	public static void main(String[] args) {
		Solution s=new Solution();
		int [] arr= {4,2,2,6,4};
		int count=s.countArray(arr, 6);
		System.out.println(count);
		
		
	}

}
