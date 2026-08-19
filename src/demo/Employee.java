package demo;

import java.util.HashMap;
import java.util.Map.Entry;

public class Employee {
public String getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(String employeeID) {
		this.employeeID = employeeID;
	}

	public String getEmployeename() {
		return employeename;
	}

	public void setEmployeename(String employeename) {
		this.employeename = employeename;
	}

String employeeID;
String employeename;
/*
	@Override
public int hashCode() {
	return 123;
}

@Override
public boolean equals(Object obj) {
	return false;
}*/

	public Employee(String employeeID, String employeename) {
	super();
	this.employeeID = employeeID;
	this.employeename = employeename;
}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((employeeID == null) ? 0 : employeeID.hashCode());
		result = prime * result + ((employeename == null) ? 0 : employeename.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		return false;
	}

	public static void main(String[] args) {
		HashMap<Employee,String>hmap=new HashMap<>();
		Employee e1=new Employee("101", "A");
		Employee e2=new Employee("101", "A");
		hmap.put(e1, "CS");
		hmap.put(e2, "IT");
		for (Entry<Employee, String> entry : hmap.entrySet())  {
            System.out.println("Key = " + entry.getKey() + 
                             ", Value = " + entry.getValue()); 
	}
}

}
