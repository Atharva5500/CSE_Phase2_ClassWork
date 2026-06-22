package multithreading1;

public class Hello {
	public static void main(String[] args) {
			World t1=new World("Sheela");
			World t2=new World("Munni");
			World t3=new World("Shilpa");
			World t4=new World("Shakila");
			World t5=new World("Janni");
			t5.setName("Jawani");
			t1.start();
			t2.start();
			t3.start();
			t4.start();
			t5.start();
			for(;;) {
				System.out.println(Thread.currentThread().getName()+": Hello");
			}
	}

}
