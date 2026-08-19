package demo;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DemoTest7 {

	public static void main(String[] args) {
        Integer[] firstArray = new Integer[] { 10 , 20 , 30 , 40 };
Integer[] secondArray = new Integer[] { 20, 50 , 60 , 70 , 80 };
/*Object[] merged = 
        Stream
        .of( firstArray , secondArray ).collect(Collectors.).toArray();*/
        
ArrayList<Integer> list=(ArrayList<Integer>) Stream.of(firstArray , secondArray ).flatMap(Stream :: of).sorted().collect(Collectors.toList());
ArrayList<Integer> minlist=(ArrayList<Integer>) list.stream().limit(2).collect(Collectors.toList());
ArrayList<Integer> maxList=(ArrayList<Integer>) list.stream().skip(list.size()-2).collect(Collectors.toList());  
/*for (int i=0;i<merged.length;i++){
	System.out.println(" "+merged[i]);
}*/
System.out.println(list);
System.out.println(maxList);
System.out.println(minlist); 
double double1 = .33333;
double double2 = .33333;
Double d1 = new Double(.33333);
Double d2 = new Double(.33333);
Double obj1 = new Double("2");
Double obj2 = new Double("2.0");
int a=2;
int b=2;

System.out.println(" ?  " + obj1.equals(obj2)); 
//Compare them for equality
//System.out.println(a.equals(b)); 
System.out.println(d1.equals(d2)); 
	}

}
