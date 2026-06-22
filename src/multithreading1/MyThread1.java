package multithreading1;

public class MyThread1 extends Thread{
	static int i=0;
	@Override
	public void run() {
		print();
	}
	
	public synchronized static void print() {
		for(;i<100;i++) {
			System.out.println(Thread.currentThread().getName()+":"+i);
		}
	}
	
	public static void main(String[] args) {
		MyThread1 t1=new MyThread1();
		MyThread1 t2=new MyThread1();
		MyThread1 t3=new MyThread1();
		t1.setPriority(10);
		t2.setPriority(1);
		t3.setPriority(1);
		
		t1.start();
		t2.start();
		t3.start();
	}

}
