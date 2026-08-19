package demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StudentRankStream {

	public static void main(String[] args) {
		/*List<Student> students = Arrays.asList(new Student("ABC", 1, "hindi", 90, 2),
				new Student("DEF", 2, "English", 60, 4), new Student("GHI", 3, "Maths", 80, 10),
				new Student("JKL", 4, "History", 50, 7), new Student("MNO", 1, "hindi", 120, 1),
				new Student("PQR", 2, "English", 72, 8), new Student("STW", 3, "Maths", 81, 3),
				new Student("XYZ", 4, "History", 42, 5));
		// max marks in all subjects.
		Map<String, Student> hmap = students.stream().collect(Collectors.groupingBy(Student::getSubject, Collectors
				.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(Student::getMarks)), Optional::get)));
		hmap.entrySet().stream().forEach(entry -> System.out.println(entry.getKey() + " " + entry.getValue()));

		// compute the sum of marks based on the subjects.
		Map<String, Integer> summarks = students.stream()
				.collect(Collectors.groupingBy(Student::getSubject, Collectors.summingInt(Student::getMarks)));

		// group students on the basis of subject.
		Map<String, Set<String>> groupstudents = students.stream().collect(
				Collectors.groupingBy(Student::getSubject, Collectors.mapping(Student::getName, Collectors.toSet())));
		groupstudents.entrySet().forEach(System.out::println);
		// group total number of students on the basis of subject.
		Map<String, Long> sumStudents = students.stream()
				.collect(Collectors.groupingBy(Student::getSubject, Collectors.counting()));

		// 2nd highest rank
		Student op = students.stream().sorted(Comparator.comparing(Student::getRank)).skip(1).findFirst().get();
		System.out.println(op.getRank());

		// highest rank in each subject
		Map<String, Optional<Student>> studentRank =students.stream().collect(
				Collectors.groupingBy(Student::getSubject, Collectors.minBy(Comparator.comparing(Student::getRank))));

		//Sort based on the Ranks
		List<Student>sortedList=students.stream().sorted(Comparator.comparing(Student::getRank).reversed().thenComparing(Student::getMarks)).collect(Collectors.toList());
		sortedList.stream().forEach(i->System.out.println(i.getRank()));*/
	}
}
