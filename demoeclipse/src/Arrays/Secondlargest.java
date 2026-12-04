package Arrays;

public class Secondlargest {

	public static void main(String[] args) {
		
		int [] arr= {10,20,5,8,20};
		
		int largest=0;
		int slargest=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest && arr[i+1] !=arr[i]) {
				slargest=largest;
				largest=arr[i];
			}
		}
		
		System.out.println("The Second largest number is : " +slargest);

	}

}
