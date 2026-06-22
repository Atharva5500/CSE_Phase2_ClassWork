package exception;

public class Book {
	
	public static void main(String[] args) {
		System.out.println("Start");
		int[] arr= {1,2,3};
		int a=10;
		int b=20;
		try {
			System.out.println("Hi");
			System.out.println(a/b);
			try {
			System.out.println(arr[5]);
			}catch(ArrayIndexOutOfBoundsException e) {
				System.out.println(e.getMessage());
			}
			finally {
				System.out.println("inner");
			}
			System.out.println("Hello");
			
		}catch(ArithmeticException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
			
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}finally{
			
		}
		
		
		try {
			Class.forName("Pen");
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}finally {
			
		}
		
		System.out.println("End");
		
		
	}

}
