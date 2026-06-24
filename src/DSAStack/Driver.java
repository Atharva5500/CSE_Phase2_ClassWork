package DSAStack;

import java.util.Stack;

public class Driver {
	
	public static void main(String[] args) {
		MyStack s=new MyStack();
		System.out.println(s);
		s.push(30);
		s.push(40);
		s.push(50);
		System.out.println(s);
		
		Stack s1=new Stack();
		s1.push(30);
		s1.push(40);
		s1.push(50);
		System.out.println(s1);
	}

}
