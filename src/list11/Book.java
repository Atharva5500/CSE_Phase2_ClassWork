package list11;

import java.util.Objects;

public class Book implements Comparable<Book>{
	
	int price;
	String name;
	
	
	
	public Book(int price, String name) {
		super();
		this.price = price;
		this.name = name;
	}



	@Override
	public String toString() {
		return "Book [price=" + price + ", name=" + name + "]";
	}



	@Override
	public int hashCode() {
		return Objects.hash(name, price);
	}

	@Override
	public boolean equals(Object obj) {
		Book other = (Book) obj;
		return Objects.equals(name, other.name) && price == other.price;
	}



	@Override
	public int compareTo(Book o) {
	
		return price-o.price;
	}
	
	
	

}
