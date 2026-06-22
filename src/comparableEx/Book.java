package comparableEx;

public class Book implements Comparable{
	int price;
	String title;
	public Book(int price, String title) {
		super();
		this.price = price;
		this.title = title;
	}
	@Override
	public String toString() {
		return "Book [price=" + price + ", title=" + title + "]";
	}
	@Override
	public int compareTo(Object o) {
		Book b=(Book)o;	
		if(this.price>b.price) 
			return 1;
		else if(this.price<b.price) 
			return -1;
		else return 0;
		
	}
	
//	@Override
//	public int compareTo(Object o) {
//		Book b=(Book)o;
//		return b.title.compareTo(title);
//		
//	}
	
	
	
	

}
