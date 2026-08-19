package demo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamsStringExample {
	//print the first nonrepeating element
	//print the first repeating elements
	//print the distinct elements.

	public static void main(String[] args) {
		String s="Hello Word";
		Map<Character,Long>hmap=s.chars().mapToObj(i -> (char) i)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
		Optional<Character>c=hmap.entrySet().stream().filter(i->i.getValue()==1).map(e->e.getKey()).findFirst();
		System.out.println(c.get());
		Optional<Character>cc=hmap.entrySet().stream().filter(i->i.getValue()>1).map(e->e.getKey()).findFirst();
		System.out.println(cc.get());
		
		hmap.entrySet()
        .stream()
        .filter(entry -> entry.getValue() ==1)
        .forEach(entry -> System.out.print(entry.getKey()));
		System.out.println();
		
		s.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
		//For example, to compute the set of last names of people in each city,where the city names are sorted
		List<Person>people=new ArrayList<>();
		Person p1=new Person("anam","sharma","England");
		Person p2=new Person("ahad","fatima","China");
		Person p3=new Person("nigaar","khan","dubai");
		Person p4=new Person("nabeeela","akhtar","bangladesh");
		people.add(p1);
		people.add(p2);
		people.add(p3);
		people.add(p4);
		Map<String, Set<String>> namesByCity
        = people.stream().collect(Collectors.groupingBy(Person::getCity, Collectors.mapping(Person::getLastName, Collectors.toSet())));
		namesByCity.entrySet().forEach(System.out::println);
		List<Person>sortedList=people.stream().sorted(Comparator.comparing(Person::getLastName).thenComparing(Person::getCity)).collect(Collectors.toList());
	sortedList.stream().forEach(entry -> System.out.printf(entry.getLastName()," ",entry.getCity()));
	

	}
}
