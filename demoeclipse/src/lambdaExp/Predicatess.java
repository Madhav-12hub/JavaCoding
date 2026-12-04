package lambdaExp;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Predicatess {
	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(1,2,3,4,5,6,7);

		Predicate<Integer> isEven = x -> x % 2 == 0;
		
		for(int n : list) {
			if(isEven.test(n)) {
				System.out.println(n);
			}
		}
		

	}

}
