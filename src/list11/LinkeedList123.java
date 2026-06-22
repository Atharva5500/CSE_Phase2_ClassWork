package list11;

import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

public class LinkeedList123 {
	
	
	public static void main(String[] args) {
		PriorityQueue<Integer> pq=new PriorityQueue<Integer>();
		pq.offer(20);
		pq.offer(5);
		pq.offer(30);
		pq.offer(10);
		pq.offer(2);
		pq.offer(9);
		pq.offer(1);
		
		System.out.println(pq);
		
		System.out.println(pq.poll());//1
		System.out.println(pq);
		
		System.out.println(pq.poll());//3
		System.out.println(pq);
		
		
		
		
	}

}
