package demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class stringRemoveDuplicate {

	public static void removeDuplicate(String s) {
		Map<String,Integer>hmap=new HashMap<>();
		char[] c = s.toCharArray();
	    List<Character> list = new ArrayList<>();
	    for(char ch : c) 
	    {
	        list.add(ch);
	    }
	   list.stream().distinct().collect(Collectors.toList()).forEach(System.out::print);
	}

	public static void main(String[] args) {
		String s = "ssfgttuiooosst";
		
		removeDuplicate(s);
	}

}
