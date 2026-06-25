package DSAQueue;

public class Driver {
	
	public static void main(String[] args) {
//		MyQueue q=new MyQueue();
//		q.enqueue(10);
//		q.enqueue(50);
//		q.enqueue(870);
//		q.enqueue(90);
//		System.out.println(q);
//		q.dequeue();
//		System.out.println(q);
		
		QueueArray q=new QueueArray();
		q.enqueue(100);
		q.enqueue(200);
		q.enqueue(300);
		q.enqueue(400);
		q.enqueue(500);
		while(!q.isEmpty()) {
			System.out.println(q.dequeue());
		}
		System.out.println(q.isEmpty());
		
		
	}

}
