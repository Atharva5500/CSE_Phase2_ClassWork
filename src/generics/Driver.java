package generics;

public class Driver {
	
	public static void main(String[] args) {
		MyNumber m=new MyNumber("Hi");
		MyNumber m1=new MyNumber(23);
		
		Integer[] i= {1,2,3,4};
		String[] s= {"A","B"};
		
		MyNumber.print(i);
		MyNumber.print(s);
		
	}

}
