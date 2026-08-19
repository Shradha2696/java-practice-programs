package demo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DemoTest4 {
	public static void main(String[] args) {
		String str="Welcome to the EPAM to the epam Epam";
		String[] strarray=str.split(" ");
		List<String>list=Arrays.asList(strarray);
		System.out.println(list);
		Map<String, Long> map=list.stream().map(i->i.toUpperCase()).collect( Collectors.groupingBy( Function.identity(), Collectors.counting()));
	    for(Map.Entry m : map.entrySet()){
		System.out.println(m.getKey() +" " +m.getValue());
	    }
		  String s = "quick brown fox jumps over lazy dog";
	        // reverse a String using Java 8
	        String reverseStr = Stream.of(s)
	                .map(string -> new StringBuilder(string).reverse())
	                .collect(Collectors.joining());
	        System.out.println(reverseStr);
	
	    
	}

}
