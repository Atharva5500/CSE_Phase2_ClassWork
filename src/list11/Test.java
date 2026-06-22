package list11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Test {
	
	public static void main(String[] args) {
		ArrayList list=new ArrayList();//hetro
		
		list.add(10);
		list.add("Shakila");
		
//		System.out.println(list);
//		System.out.println(list.get(0));
		
		ArrayList<Integer> arr=new ArrayList<>();//homo
		
		arr.add(70);
		arr.add(30);
		arr.add(90);
		arr.add(40);
		arr.add(110);
		arr.add(880);
		
		
//		System.out.println(arr.get(4));
//		System.out.println(arr.getFirst());
//		System.out.println(arr.getLast());
		
		//**Iteration Of List
		
		//For loop
		
//		for(int i=0;i<arr.size();i++) {
//			System.out.println(arr.get(i));
//		}
		
		//For Each
		
//		for(Integer n:arr) {
//			System.out.println(n);
//		}
		
		
		//Iterator
		
//		Iterator<Integer> i=arr.iterator();
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
		
		//ListIterator
		
//		ListIterator<Integer> li=arr.listIterator();
//		while(li.hasNext()) {
//			System.out.print(li.next()+", ");
//		}
//		System.out.println();
//		while(li.hasPrevious()) {
//			System.out.print(li.previous()+", ");
//		}
		
		
		
	}

}
