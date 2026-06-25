package DSAQueue;

public class QueueArray {
	int rear=-1;
	int front=-1;
	int capacity=5;
	int size=0;
	Integer[] arr;
	public QueueArray() {
		arr=new Integer[capacity];
	}
	public QueueArray(int capacity) {
		arr=new Integer[capacity];
		this.capacity=capacity;
	}
	public boolean isEmpty() {
		return size==0;
	}
	public boolean isFull() {
		return (rear+1)%capacity==front;
	}
	
	public void enqueue(Integer data){
		if(isFull()) {
			System.out.println("Queue full");
			return;
		}
		if(front==-1) {
			front=0;
		}
		rear=(rear+1)%capacity;
		arr[rear]=data;
		size++;
		
	}
	
	public Integer dequeue(){
		if(front==-1) return null;
		if(front==rear) {
			int temp=arr[front];
			front=rear=-1;
			size--;
			return temp;
		}else {
			int temp=arr[front];
			front=(front+1)%capacity;
			size--;
			return temp;
		}
	}
	
	public Integer peek(){
		if(front==-1) return null;
		return arr[front];
	}
	
	
	public void display() {
		if(size==0) {
			System.out.println("Empty");
			return;
		}
		int i=front;
		while(true) {
			System.out.print(arr[i]+", ");
			
			if(i==rear) break;
			
			i=(i+1)%capacity;
		}
	}

}
