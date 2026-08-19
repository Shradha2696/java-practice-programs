package demo;

public class Student {
private String name;
private int rollno;
private String subject;
private int marks;
private int rank;
	public int getRank() {
	return rank;
}
public void setRank(int rank) {
	this.rank = rank;
}
	public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getRollno() {
	return rollno;
}
public void setRollno(int rollno) {
	this.rollno = rollno;
}
public String getSubject() {
	return subject;
}
public void setSubject(String subject) {
	this.subject = subject;
}
public int getMarks() {
	return marks;
}
public void setMarks(int marks) {
	this.marks = marks;
}

	public Student(String name, int rollno, String subject, int marks,int rank) {
	super();
	this.name = name;
	this.rollno = rollno;
	this.subject = subject;
	this.marks = marks;
	this.rank = rank;
}


}
