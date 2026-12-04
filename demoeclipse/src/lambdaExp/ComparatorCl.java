package lambdaExp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ComparatorCl {
	public static void main(String [] args) {
		List<Integer> map=new ArrayList<>();
		map.add(25);
		map.add(26);
		map.add(28);
		map.add(99);
		map.add(55);
		
		Collections.sort(map, (a,b)-> a-b);
		System.out.println(map);
		
		
	}

}
