package generics;

public class MyNumber {
	
	public<T> MyNumber(T data) {
		System.out.println(data);
		
	}
	
	
	public static <T>void print(T[] arr) {
		for(T e:arr) {
			System.out.print(e+", ");
		}
	}
	
	
	
	

	

	


	
	

}
