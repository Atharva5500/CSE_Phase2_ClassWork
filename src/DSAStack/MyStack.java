package DSAStack;

public class MyStack {
	
	static class Node{
		Integer data;
		Node next;
		Node(Integer data){
			this.data=data;
			next=null;
		}
	}
	Node top;
	
	public boolean isEmpty() {
		return top==null;
	}
	
	public void push(Integer data) {
		Node newNode=new Node(data);
		if(isEmpty()) {
			top=newNode;
			return;
		}
		newNode.next=top;
		top=newNode;
	}
	
	public Integer pop() {
		if(isEmpty()) {
			return null;
		}
		
		Node temp=top;
		top=top.next;
		return temp.data;
		
	}
	
	public Integer peek() {
		if(isEmpty()) {
			return null;
		}
		return top.data;
	}
	
	@Override
	public String toString() {
		String res="";
		Node temp=top;
		while(temp!=null) {
			res=temp.data+", "+res;
			temp=temp.next;
		}
		
		return "["+res+"]";
	}
	
	
	

}
