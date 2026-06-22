package comparatorEx;

import java.util.Arrays;

public class BookDriver {
	public static void main(String[] args) {
		Book[] b=new Book[5];
		
		b[0]=new Book(200,"Harry Potter");
		b[1]=new Book(500,"Sheela ki Jawani");
		b[2]=new Book(100,"Word");	
		b[3]=new Book(400,"Plus");
		b[4]=new Book(900,"Bottle");
		
		System.out.println(Arrays.toString(b));
		Arrays.sort(b,new BookPriceComparator());
		System.out.println(Arrays.toString(b));
	}

}
