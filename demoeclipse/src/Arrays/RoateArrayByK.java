package Arrays;

import java.util.Arrays;

class Solutionn{
	public void reverse(int [] arr, int start, int end, int k) {
	    k=k%arr.length;
	    reverse(arr,start,k-1);
	    reverse(arr,k,arr.length-1);
	    reverse(arr,0,arr.length-1);
	}
	public void reverse(int [] arr,int start, int end) {
		while(start<=end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}
}
public class RoateArrayByK {
	public static void main(String [] args) {
		int arr[]= {1,2,3,4,5,6,7};
		Solutionn obj=new Solutionn();
		
		obj.reverse(arr, 0, arr.length-1,4);
		System.out.println(Arrays.toString(arr));
		
}

}
