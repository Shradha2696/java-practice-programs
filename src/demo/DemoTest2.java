package demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class DemoTest2 {

	public static void main(String[] args) {
	//sort the map by value using java8
		Map<Integer,String> cars = new HashMap<>();
		cars.put( 500000,"ABC");
		cars.put( 900000,"DEF");
		cars.put( 700000,"GHI");
		cars.put(400000,"JKL");
		cars.put(300000,"MNO");
		cars.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		//sort based on the value
		//before java8
		Set<Entry<Integer, String>> entrySet=cars.entrySet();
		List<Entry<Integer, String>>listofname=new ArrayList<>(entrySet);
		Collections.sort(listofname,new Comparator<Entry<Integer, String>>() {
			
			@Override
			public int compare(Entry<Integer, String> o1, Entry<Integer, String> o2) {
				// TODO Auto-generated method stub
				return o1.getKey()-o2.getKey();
			}
		});
	//for(Entry<Integer, String> ele:listofname)	
	//System.out.println(ele.getKey() +" "+ ele.getValue());
//////////////////////////////////	
	//after java8
	Map<Integer,String> updatedcars=cars.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
//System.out.println(updatedcars);
//cars.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(System.out::println);
/////////////////////////
//if Map does not have primitiveData types,or have objects how will we sort


//before java8
/*Map<Student,Integer>map=new TreeMap<Student,Integer>(new Comparator<Student>() {
	@Override
	public int compare(Student o1, Student o2) {
		// TODO Auto-generated method stub
		return o1.getMarks()-o2.getMarks();
	}
});*/
Map<Student,Integer>map=new HashMap<>();
map.put(new Student("ABC", 1, "hindi", 90,3), 100);
map.put(new Student("DEF", 2, "English", 60,1), 200);
map.put(new Student("GHI", 3, "Maths", 80,4), 300);
map.put(new Student("JKL", 4, "History", 50,2), 400);
Map<Integer,Student>map2=new HashMap<>();
map2.put(100,new Student("ABC", 1, "hindi", 90,3));
map2.put(200,new Student("DEF", 2, "English", 60,1));
map2.put(300,new Student("GHI", 3, "Maths", 80,4));
map2.put(400,new Student("JKL", 4, "History", 50,2));
//System.out.println(map);
//after java8
map.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(Student::getMarks))).forEach(System.out ::println);
 System.out.println(" for des order");
map.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(Student::getMarks).reversed())).forEach(System.out ::println);




	}}
