package demo;

public class Person {
String firstname;
String lastName;
String city;
	public Person(String firstname, String lastName, String city) {
	super();
	this.firstname = firstname;
	this.lastName = lastName;
	this.city = city;
}
	public String getFirstname() {
	return firstname;
}
public void setFirstname(String firstname) {
	this.firstname = firstname;
}
public String getLastName() {
	return lastName;
}
public void setLastName(String lastName) {
	this.lastName = lastName;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
