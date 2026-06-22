package DSALinkedList;

import DSALinkedList.SinglyLinkedList.Node;

public class SinglyLinkedList {
	
	static class Node{
		Integer data;
		Node next;
		Node(Integer data){
			this.data=data;
			next=null;
		}	
	}
	
	Node head=null;
	Node tail=null;
	int size=0;
	
	public void addLast(Integer data) {
		Node newNode=new Node(data);
		//if empty
		if(head==null) {
			head=newNode;
			tail=newNode;
			size++;
			return;
		}
		tail.next=newNode;
		tail=newNode;
		size++;	
	}
	
	public void add(Integer data) {
		addLast(data);
	}
	
	public void addFirst(Integer data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			tail=newNode;
			size++;
			return;
		}
		newNode.next=head;
		head=newNode;
		size++;
	}
	
	public boolean isEmpty() {
		return size==0;
	}
	
	public int size() {
		return size;
	}
	
	public void add(int index,Integer data) {
		if(index>size || index<0) {
			throw new IndexOutOfBoundsException();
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
		newNode.next=temp.next;
		temp.next=newNode;
		size++;
	}
	
	
	
	
	
	
	@Override
	public String toString() {
		Node temp=head;
		
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		return null;
	}
	
	
	

}
