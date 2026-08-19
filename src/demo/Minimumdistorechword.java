package demo;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class Minimumdistorechword {

	private static int shortestDistance(String[] s, String word1, String word2) {
	    int d1 = -1, d2 = -1;
	    int ans = Integer.MAX_VALUE;
	 
	    // Traverse the string
	    for (int i = 0; i < s.length; i++) {
	        if (s[i] == word1)
	            d1 = i;
	        if (s[i] == word2)
	            d2 = i;
	        if (d1 != -1 && d2 != -1)
	            ans = Math.min(ans, Math.abs(d1 - d2));
	    }
	 
	    // Return the answer
	    return ans;
	}  

        

	private static Optional<Employee> usersByName(ArrayList<Employee>list,String name) {
		ArrayList<Employee> list1=(ArrayList<Employee>) list.stream().filter(m->m.getEmployeename().equals(name)).collect(Collectors.toList());
		 Optional<Employee> opt = Optional.ofNullable(list.get(0));
		return opt;		
	}
	public static void main(String[] args) {
		 String[] S
	        = { "the", "quick", "the" ,"brown", "fox", "quick" ,"fox"};
		 int[] arr
	        = { 1,2,3,5,6};
	    String word1 = "the", word2 = "fox";
	 
	    // Function Call
	   System.out.println(shortestDistance(S, word1, word2));
		Employee e1=new Employee("101", "A");
		Employee e2=new Employee("101", "A");
		ArrayList<Employee> list=new ArrayList<Employee>();
		list.add(e1);
		list.add(e2);
	   Optional<Employee> user = usersByName(list,"C");
	   //usersByName(list,"C").ifPresent(user -> user.setEmployeename("D"));

	}



}
