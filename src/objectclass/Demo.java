package objectclass;

public class Demo {
	
	public static void main(String[] args) {
		
		Book b=new Book();
		b.title="Harry Potter";
		b.price=2000;
		
		Book b1=new Book();
		b1.title="Harry Potter";
		b1.price=2000;
		System.out.println(b==b1);//false
		System.out.println(b.equals(b1));//true
		
		
	}

}
