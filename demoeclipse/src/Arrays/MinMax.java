package Arrays;

public class MinMax {
	public static void main(String [] args) {
		
		int [] arr= {7,8,9,4,1,45,66,98,102,220,48,450};
		
		int min=arr[0];
		int max=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] < min) {
				min=arr[i];
				
			}else if (arr[i]>max){
				max=arr[i];
			}
		}
		System.out.println("The Min Value : " +min);
		System.out.println("The max value : " +max);
	}

}
