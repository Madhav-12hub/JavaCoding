package Arrays;

public class BuySell {
	public static void main(String [] args) {
		
		
		int arr[]= {1,9,7,2,1,0};
		
		int n=arr.length;
		
		int buyday=0;
		int sellday=0;
		int maxprofit=0;
		
		
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n-1;j++) {
				int currentprice=arr[j]-arr[i];
				if(currentprice > maxprofit) {
					maxprofit=currentprice;
					buyday=i;
					sellday=j;
				}
			}
			
		}
		
		System.out.println("The BuysDay is : " +buyday+ " i.e Monday");
		System.out.println("The SellDay is : " +sellday+ " i.e Tuesday");
		System.out.println("The Profity : " +maxprofit);
		
	}

}
