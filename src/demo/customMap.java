package demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;

// Java program to Demonstrate How to
// Implement Static and Non-static Classes

// Class 1
// Helper class
class customMap {
public static void main(String[]args){
	String input = "Item1 10 Item2 25 Item3 30 Item4 45";
	String[] words = input.split("\\s+");

    // Calculate sum using Java 8 streams
    int sum = Arrays.stream(words)
            // Filter out non-numeric words
            .filter(word -> word.matches("\\d+"))
            // Parse numeric words into integers
            .mapToInt(Integer::parseInt)
            // Sum the integers
            .sum();
    System.out.println("Sum of numbers: " + sum);
    carpojo c1=new carpojo(1999, 50000);
    carpojo c2=new carpojo(1999, 5000);
    carpojo c3=new carpojo(2022, 10000);
    carpojo c4=new carpojo(2022, 1000);
    ArrayList<carpojo>list=new ArrayList<carpojo>();
    list.add(c1);
    list.add(c2);
    list.add(c3);
    list.add(c4);
    /*System.out.println( list.stream()
            .sorted(Comparator.comparingInt(carpojo::getPrice)).collect(Collectors.toList()).get(0).getModelnumber());
    //System.out.println((list.stream().sorted((o1,o2)->o2.getPrice()-o1.getPrice())).collect(Collectors.toList()).get(0).getModelnumber());
    list.stream()
    .filter(car -> car.getPrice() == list.stream()
                                            .mapToDouble(carpojo::getPrice)
                                            .min()
                                            .orElseThrow(null))
    .min(Comparator.comparingInt(carpojo::getModelnumber))
    .ifPresent(carpojo::getModelnumber);
*/
    //Compare by ModelNumber and then Price
    Comparator<carpojo> compareByName = Comparator
                        .comparing(carpojo::getModelnumber)
                        .thenComparing(carpojo::getPrice);
     
    System.out.println( list.stream()
                    .sorted(compareByName)
                    .collect(Collectors.toList()).get(0).getPrice());
    //sort base on  twoparameters
    list.stream().sorted(Comparator.comparing(carpojo::getModelnumber)
            .thenComparing(carpojo::getPrice)).collect(Collectors.toList());
    System.out.println( list.stream()
            .collect(Collectors.groupingBy(carpojo::getModelnumber ,Collectors.minBy(Comparator.comparing(carpojo::getPrice)))));

  //Assuming employeeList is an ArrayList of Employee:
    list.stream().filter((e) -> e.getModelnumber()>1986 && e.getPrice()>4000).forEachOrdered(System.out::println);
    
    //maximum price of the car
    Optional<carpojo>op=list.stream().max(Comparator.comparing(carpojo::getPrice));
    System.out.println("maximum price of the car");
    System.out.println(op.orElseGet(null));
    
}
	
}
