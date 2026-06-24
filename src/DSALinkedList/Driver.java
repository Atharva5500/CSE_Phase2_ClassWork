package DSALinkedList;

import java.util.LinkedList;

import DSALinkedList.SinglyLinkedList.Node;

public class Driver {
	
	public static void main(String[] args) {
		SinglyLinkedList ll=new SinglyLinkedList();
		
		ll.add(100);
//		ll.add(200);
//		ll.addLast(300);
//		ll.addFirst(50);
//		ll.add(4,3000);
//		System.out.println(ll);
//		System.out.println(ll.size());
//		
//		
//		System.out.println(ll.removeFirst());
//		
//		System.out.println(ll);
//		System.out.println(ll.size());
		
		System.out.println(ll.removeLast());
		System.out.println(ll);
	}

	
}
