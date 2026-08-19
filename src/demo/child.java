package demo;

import java.io.FileNotFoundException;

public class child extends Parent {

	public child() {
		super();
		// TODO Auto-generated constructor stub
	}
	//derived class can or cannot be throwing Runtime exception because parent is throwing runtime exception
	//derived class  cannot be throwing CompileTIme exception when parent is throwing runtime exception
	//derived class is not throwing CompileTime exception and 
	//parent is throwing CompileTimeException exception,but handled it at the main
	public Integer getsum() {
		return 4;
		
	}
	public void dispaly(){
		try{
		method();	
		}
		catch(Exception e){
System.out.println("Insidecatch");
		}
	
	finally{
		System.out.println("inside finally");
	}
	}

	public void method() {
		System.out.println("Inside method");
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Parent p=new child();
		child c=new child();
		System.out.println(p.getsum());
		c.dispaly();
		// TODO Auto-generated method stub

	}

}
