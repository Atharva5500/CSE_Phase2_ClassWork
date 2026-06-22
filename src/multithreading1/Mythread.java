package multithreading1;

public class Mythread implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<2;i++) {
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			
		}
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		Mythread myThread=new Mythread();
		
		Thread t1=new Thread(myThread);
		System.out.println(t1.getState());//New
		
		t1.start();
		System.out.println(t1.getState());//Runnable
		
		Thread.sleep(2000);
		
		System.out.println(t1.getState());//Timed Waiting
		t1.join();
		
		System.out.println(t1.getState());//Terminated
		
		
	}
	
	

}
