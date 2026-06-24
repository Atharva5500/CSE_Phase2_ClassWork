package DSALinkedList;



public class DoublyLinkedList {
	
	 static class Node{
		Integer data;
		Node prev;
		Node next;
		Node(Integer data){
			this.data=data;
			prev=null;
			next=null;
		}
	}
	private Node head=null;
	private Node tail=null;
	private Integer size=0;
	
	public void addLast(Integer data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=tail=newNode;
			size++;
			return;
		}
		tail.next=newNode;
		newNode.prev=tail;
		tail=newNode;
		size++;
		
	}
	
	public void addFirst(Integer data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=tail=newNode;
			size++;
			return;
		}
		newNode.next=head;
		head.prev=newNode;
		head=newNode;
		size++;
	}
	
	public void add(int index,Integer data) {
		if(index<0 || index>size) throw new IndexOutOfBoundsException();
		if(index==0) {
			addFirst(data);
			return;
		}
		if(size==index) {
			addLast(data);
			return;
		}
		Node newNode=new Node(data);
		Node temp=head;
		for(int i=0;i<=index-2;i++) {
			temp=temp.next;
		}
		temp.next.prev=newNode;
		newNode.next=temp.next;
		newNode.prev=temp;
		temp.next=newNode;
		size++;
		
		
	}
	
	@Override
	public String toString() {
		if(size==0) return "[]";
		Node temp=head;
		
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		return null;
	}
	

}
