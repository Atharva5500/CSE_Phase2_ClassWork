package exception;

public class Pen {
	public static void m1() throws ClassNotFoundException,ArithmeticException{
		Class.forName("exception.Book");
		System.out.println("M1");
	}
	public static void m2() throws ClassNotFoundException{
		m1();	
		System.out.println("M2");
	}
	
	public static void main(String[] args) throws ClassNotFoundException{
		try {
		m2();
		}catch (Exception e) {
			System.out.println("Hnadled");
		}
		System.out.println("Main");
	}
	
	

}
