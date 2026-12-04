package Arrays;

import java.util.ArrayList;
import java.util.List;

public class DuplicatesElements {
	public static void main(String [] args) {
		int []arrs= {1,2,3,2,4,1,5};
		
		List<Integer> list=new ArrayList<>();
		
		for(int i=0;i<arrs.length;i++) {
			for(int j=i+1;j<arrs.length;j++) {
				if(arrs[i]==arrs[j] && !list.contains(arrs[i])) {
					list.add(arrs[i]);
				}
			}
		}
		System.out.println(list);
		
	}

}
