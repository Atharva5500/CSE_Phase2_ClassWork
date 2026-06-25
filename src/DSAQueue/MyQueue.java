package DSAQueue;



public class MyQueue {
	
	static class Node{
		Integer data;
		Node next;
		Node(Integer data){
			this.data=data;
			next=null;
		}
		
		
	}
	private Node front=null;
	private Node rear=null;
	private int size=0;
	
	public void enqueue(Integer data) {
		Node newNode=new Node(data);
		if(front==null) {
			front=rear=newNode;
			size++;
			return;
		}
		rear.next=newNode;
		rear=newNode;
		size++;
	}
	
	public Integer dequeue() {
		if(front==null) return null;
		Node temp=front;
		if(front==rear) {
			front=rear=null;
			size--;
			return temp.data;
		}
		front=front.next;
		size--;
		return temp.data;
		
	}
	
	public int size() {
		return size;
	}
	
	public boolean isEmpty() {
		return size==0;
	}
	
	@Override
	public String toString() {
		if(size==0) return "[]";
		Node temp=front;
		System.out.print("[");
		while(temp!=null) {
			System.out.print(temp.data+",");
			temp=temp.next;
		}
		return "]";
	}

}
