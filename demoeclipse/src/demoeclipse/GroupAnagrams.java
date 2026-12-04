package demoeclipse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
	  public List<List<String>> groupAnagrams(String[] strs){
		  if(strs==null || strs.length==0) {
			  return new ArrayList<>();
		  }
		  
		  Map<String, List<String>> map=new HashMap<>();
		  
		  for(String str : strs) {
			  
			  String freq=getanargarm(str);
			  
			  if(map.containsKey(freq)) {
				  map.get(freq).add(str);
			  }else {
				  List<String> strfreq=new ArrayList<>();
				  strfreq.add(str);
				  map.put(freq, strfreq);
			  }
			  
		  }
		  return new ArrayList<>(map.values());  
	  }
	  
	  public String getanargarm(String strs) {
		  
		  int []freq=new int[26];
		  
		  for(char c : strs.toCharArray()) {
			  freq[c-'a']++;
		  }
		  
		  StringBuilder st=new StringBuilder();
		  char c='a';
		  for(int i : freq) {
			  st.append(c);
			  st.append(i);
			  
		  }
		  return st.toString();
	  }	  
}

public class GroupAnagrams {
	public static void main(String [] args) {
		Solution s=new Solution();
		String []strs={"eat","tea","tan","ate","nat","bat"};
		s.groupAnagrams(strs);
		System.out.println(s.groupAnagrams(strs));
	}

}
