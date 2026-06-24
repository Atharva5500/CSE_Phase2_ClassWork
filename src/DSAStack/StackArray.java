package DSAStack;

public class StackArray {
	private int capacity=10;
	private int top=-1;
	Integer[] stack;
	StackArray(){
		stack=new Integer[capacity];
		
	}
	StackArray(int capacity){
		stack=new Integer[capacity];
		this.capacity=capacity;
	}
	
	public boolean isEmpty() {
		return top==-1;
	}
	
	
	public void push(Integer data) {
		if(top==capacity-1) {
			resize();
		}
		stack[++top]=data;
	}

	public Integer peek() {
		if(top==-1) return null;
		return stack[top];
	}
	public Integer pop() {
		if(top==-1) return null;
		Integer temp=stack[top];
		stack[top--]=null;
		return temp;
		
	}
	
	 private  void resize() {
		capacity=capacity*2;
		Integer[] newStack=new Integer[capacity];
		for(int i=0;i<=top;i++) {
			newStack[i]=stack[i];
		}
		stack=newStack;
	}
	
	@Override
	public String toString() {
		String res="";
		for(int i=0;i<=top;i++) {
			res+=stack[i]+", ";
		}
		return res;
	}
}
