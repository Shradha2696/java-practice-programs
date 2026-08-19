package demo;

import java.util.Stack;

public class BalancedParenthisis {

	public static void main(String[] args) {
		//String s="()[{}()]";
		String s="([)";
		if(isValid(s)==true)
		System.out.println("True");
		else
		System.out.println("False");

	}

	private static boolean isValid(String s) {
		Stack<Character> stack = new Stack<>();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (isopening(ch))
				stack.push(s.charAt(i));
			else {
				if (stack.isEmpty()) {
					return false;
				} else if (!isMatching( stack.peek(),ch)) {
					return false;
				}

				else {
					stack.pop();
				}
			}
		}
	return stack.isEmpty();
	}
	static boolean isopening(char ch){
		return ch=='('||ch=='{'||ch=='[';
		
	}
	static boolean isMatching(char ch1,char ch2){
		return (ch1=='(' && ch2==')')||(ch1=='{' && ch2=='}')||(ch1=='[' && ch2==']');
		
		
	}

}
