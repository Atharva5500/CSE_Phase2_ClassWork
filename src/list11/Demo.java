package list11;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Demo {
	public static void main(String[] args) {
		Stack<Integer> st=new Stack<>();
		st.push(20);
		st.push(30);
		st.push(40);
		System.out.println(st);//20,30,40
		
		System.out.println(st.peek());//40
		
		System.out.println(st);//20,30,40
		
		System.out.println(st.pop());//40
		
		System.out.println(st);//20,30
		
		System.out.println(st.search(30));//2
	}

}
