package objectclass;

public class Driver {
	
	public static void main(String[] args) {
		
		Book b1=new Book();
		b1.title="Harry Potter";
		b1.price=2000;
		
		Book b2=new Book();
		b2.title="Harry Potter";
		b2.price=2000;
		System.out.println(b1.hashCode());//1915285925
		System.out.println(b2.hashCode());//1915285925	
		
		
	}

}
