package multithreading1;

public class World extends Thread{
	public World(String name){
		super(name);
	}
	@Override
	public void run() {
		for(;;) {
			System.out.println(Thread.currentThread().getName()+": World");
		}
	}
}
