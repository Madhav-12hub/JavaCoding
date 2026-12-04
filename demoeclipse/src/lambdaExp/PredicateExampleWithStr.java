package lambdaExp;

import java.util.function.Predicate;

public class PredicateExampleWithStr {
	public static void main(String[] args) {

		Predicate<String> stringStartWithM = x -> x.toLowerCase().charAt(0)=='m';
		System.out.println(stringStartWithM.test("MadhavMogulla"));
	}

}
