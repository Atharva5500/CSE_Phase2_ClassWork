package comparatorEx;

public class Book {
	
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

}
