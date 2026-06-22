package set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Demo {
	
	public static void main(String[] args) {
//		HashSet<Integer> hs=new HashSet<Integer>();
//		hs.add(20);
//		hs.add(21);
//		hs.add(16);
//		hs.add(4);
//		
//		System.out.println(hs);
		
//		LinkedHashSet<Integer> lhs=new LinkedHashSet<Integer>();
//		
//		lhs.add(20);
//		lhs.add(2);
//		lhs.add(4);
//		
//		System.out.println(lhs);//[20, 2, 4]
		
		TreeSet<Integer> ts=new TreeSet<Integer>();
		ts.add(10);
		ts.add(4);
		ts.add(1);
		ts.add(14);
		ts.add(19);
		ts.add(8);
		
		System.out.println(ts);//[1, 4, 8, 10, 14, 19]
		
	}

}
