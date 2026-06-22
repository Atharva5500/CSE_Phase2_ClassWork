package objectclass;

import java.util.Objects;

public class Book {
	String title;
	int price;
	
	@Override
	public int hashCode() {
		return Objects.hash(title,price);
	}

}
