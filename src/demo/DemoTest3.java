package demo;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
public class DemoTest3 {
	public static void main(String[] args) {
		List<String> employees=Arrays.asList("ram","shayam","tom","jerry");
		
		String capitalmergedString=employees.stream().map(name -> name.substring(0, 1).toUpperCase() + name.substring(1)).collect(Collectors.joining(""));
		System.out.println("THE CAPITAL MERGED STRING IS  "+capitalmergedString);
		System.out.println(employees.stream().map(name->name.length()+name).collect(Collectors.joining("")));
		
		//How to find employees name starting with alphabet A using stream API
		System.out.println(employees.stream().filter(name->name.startsWith("t")).collect(Collectors.toList()));
		
		//Merge two Employee ArrayList and sort by age in using java8 stream API
		List<Student> employees1=Arrays.asList(new Student("ABC", 1, "hindi", 90,3),new Student("DEF", 2, "English", 60,7),new Student("GHI", 3, "Maths", 80,5),new Student("JKL", 4, "History", 50,10));
		List<Student> employees2=Arrays.asList(new Student("MNO", 1, "hindi", 120,1),new Student("PQR", 2, "English", 72,2),new Student("STW", 3, "Maths", 81,3),new Student("XYZ", 4, "History", 42,4));
		List<Student> mergedAndSorted=Stream.concat(employees1.stream(),employees2.stream()).sorted(Comparator.comparingInt(Student::getMarks)).collect(Collectors.toList());
		mergedAndSorted.stream().forEach(student->System.out.println(student.getMarks()));
		
		//Find even numbers from ArrayList and find the sum of all numbers using Java 8 stream API
		List<Integer> numbers=Arrays.asList(1,2,3,4,5,6,7,8,9);
		System.out.println("SUM IS  "+numbers.stream().filter(i->i%2==0).mapToInt(Integer::intValue).sum());
		
		 // Compute sum of marks by subject
		  Map<String, Integer> totalBySubjects= mergedAndSorted.stream().collect(Collectors.groupingBy(Student::getSubject,Collectors.summingInt(Student::getMarks)));
		  totalBySubjects.entrySet().stream().forEach(System.out ::println);
		  
		  // Group students by subjects
		  Map<String, Long> totalStuBySubjects= mergedAndSorted.stream().collect(Collectors.groupingBy(Student::getSubject,Collectors.counting()));
		  totalStuBySubjects.entrySet().stream().forEach(System.out ::println);
		  boolean flag=false;
		  String[] a1={"one","two","two"};
		  String[] a2={"one","two"};
		  if(Arrays.stream(a1).count()==Arrays.stream(a2).count()){
		 flag=Arrays.stream(a1).unordered().allMatch(ele->Arrays.stream(a2).anyMatch(ele::equals));}
		  System.out.println(flag);
	}
}
