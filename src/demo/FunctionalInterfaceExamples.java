package demo;

public class FunctionalInterfaceExamples {

	public static void main(String[] args) {
		double width=10.0;
		double pi=3.14;
		area squarearea=()->System.out.println("Square area  "+width*width);
		area circlearea=()->System.out.println("Circle area  "+pi*width*width);
		sum sum=(x,y)->System.out.println("sum  "+(x+y));
		sum.calculateSum(10.0, 20.0);
		circlearea.calculateArea();
		squarearea.calculateArea();
	}

}
