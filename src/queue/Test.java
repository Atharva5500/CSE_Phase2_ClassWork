package queue;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Test {
	
	public static void main(String[] args) {
		Queue<Integer> singleEnded=new LinkedList<Integer>();
		
		singleEnded.offer(10);
		singleEnded.offer(40);
		singleEnded.offer(7);
		singleEnded.offer(9);
		System.out.println(singleEnded);//10,40,7,9
		singleEnded.poll();
		singleEnded.poll();
		System.out.println(singleEnded);//7,9
		
		
		Deque<Integer> doubleEnded=new LinkedList<Integer>();
		
		doubleEnded.offer(10);
		doubleEnded.offer(20);
		doubleEnded.offerLast(30);
		doubleEnded.offerFirst(50);

		System.out.println(doubleEnded);//50,10,20,30
		doubleEnded.pollFirst();
		doubleEnded.pollLast();
		
		System.out.println(doubleEnded);//10,20
	}

}
