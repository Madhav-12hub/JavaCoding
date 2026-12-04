package infosysPrep;

public class ReverseStr {
	public static void main(String [] args) {
		String val="vishnu";
		
		String sp="";
		
		for(int i=val.length()-1;i>=0;i--) {
			sp=sp+val.charAt(i);
		}
		System.out.println(sp);
	}

}
