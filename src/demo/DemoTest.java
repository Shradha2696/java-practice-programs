package demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class DemoTest {

	private static final int String = 0;

	public static void main(String[] args) {
		List<String> employees=Arrays.asList("ram","shayam","tom","jerry");
		List<String>filteredList=employees.stream().filter(employee->!employee.isEmpty()).collect(Collectors.toList());
		System.out.println("FILTERED LIST "+filteredList);
		//printing a mergedString
		String mergedString=employees.stream().filter(employee->!employee.isEmpty()).collect(Collectors.joining(", "));
		System.out.println("MERGED LIST "+mergedString);
		

		//printing squares of a number
		List <Integer>numbers=Arrays.asList(3,2,4,5,6,7);
		Set<Integer> set=numbers.stream().map(i->i*i).collect(Collectors.toCollection(TreeSet::new));
		System.out.println("PRITING SQUARES OF NUMBERS  "+set);
		//get max,min,sum,avg of the numbers in the list
		System.out.println("TOTAL  "+numbers.stream().mapToInt(Integer::intValue).sum());
		System.out.println("MAXIMUM  "+numbers.stream().mapToInt(Integer::intValue).max());
		//print count of emptyStrings
		List<String> strings=Arrays.asList("Ram","Shayam","Tom","Jerry","","");
		long count=strings.stream().filter(employee->employee.isEmpty()).count();
		System.out.println("PRINTING COUNT OF EMPTY STRINGS  "+count);
		
		//understanding Limit ,printing just the square of 2 numbers
		numbers.stream().map(i->i*i).limit(2).sorted().forEach(i-> System.out.println(i+"#Limit"));
	 List<Integer> no = Arrays.asList(5, 9, 11, 2, 8, 21, 1);
		 
		 int secondLargestNumber = no
	                .stream()
	                .sorted(Comparator.reverseOrder())
	                .skip(no.size()-2)
	                .findFirst()
	                .get();
		 System.out.println("secondLargestNumber"+secondLargestNumber);
		
		//there is a map that has carnames sort the cars accoring to their price
		Map<String, Integer> cars = new HashMap<>();
		cars.put("ABC", 500000);
		cars.put("DEF", 900000);
		cars.put("GHI", 700000);
		cars.put("JKL", 400000);
		cars.put("MNO", 300000);
		Map<String, Integer> result = cars.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
                        //(oldValue, newValue) -> oldValue, LinkedHashMap::new));
		System.out.println(result);
/*		Map<String, List<Student>> newmap = map.entrySet()
                .stream()
                .map(e -> new MapValues(e.getKey(), e.getValue()))
                .sorted(new MapValuesComp())
                .collect(Collectors.toMap(MapValues::getKey, MapValues::getStdns, (e1, e2) -> e1, LinkedHashMap::new));
//Printing the sorted values
newmap.entrySet().stream().forEach(e -> System.out.println(e.getKey() + " : " + e.getValue().get(0).absentDates));*/

}
		
		
		/*// TODO Auto-generated method stub
		// Accumulate names into a List
	     List<String> list = employees.stream().map(person::getName).collect(Collectors.toList());

	     // Accumulate names into a TreeSet
	     Set<String> set = employees.stream().map(person::getName).collect(Collectors.toCollection(TreeSet::new));

	     // Convert elements to strings and concatenate them, separated by commas
	     String joined = employees.stream()
	                           .map(Object::toString)
	                           .collect(Collectors.joining(", "));

	     // Compute sum of salaries of employee
	     int total = employees.stream().collect(Collectors.summingInt(employee::getSalary));



	 

	     // Partition students into passing and failing
	     Map<Boolean, List<Student>> passingFailing =
	         students.stream()
	                 .collect(Collectors.partitioningBy(s -> s.getGrade() >= PASS_THRESHOLD));

	 
*/
	}


