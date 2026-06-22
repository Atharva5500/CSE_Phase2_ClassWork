package list11;

import java.util.ArrayList;
import java.util.Collections;



public class BookDriver {
	
	public static void main(String[] args) {
		ArrayList<Book> bl=new ArrayList<>();
		bl.add(new Book(200,"Harry Potter"));
		bl.add(new Book(300,"Sheela Ki jawani"));
		
//		System.out.println(bl);
		
		ArrayList<Book> bb2=new ArrayList<>();
		
		bb2.add(new Book(5500,"Munna Bhai"));
		bb2.add(new Book(2600,"MBBS"));
		
		bl.addAll(bb2);
		
//		System.out.println(bl);
		
		
		Book b1=new Book(5500,"Munna Bhai");
//		
		System.out.println(bl.contains(b1));
		System.out.println(bl.containsAll(bb2));
		
		System.out.println(bl.indexOf(b1));
//		
		
		
//		Collections.sort(bl);
		
//		Collections.sort(bl,new BookPriceComparator());
//		
//		System.out.println(bl);
		
		
		
//		ArrayList<Integer> arr=new ArrayList<>();	
//		arr.add(34);
//		arr.add(67);
//		arr.add(3);
//		arr.add(7);
//		arr.add(14);
//		arr.add(57);	
//		arr.add(4, 100);	
////		System.out.println(arr);
//////		System.out.println(arr.remove((Integer)100));
////		System.out.println(arr);		
//		ArrayList<Integer> demo=new ArrayList<>();
//		demo.add(7);
//		demo.add(14);		
////		arr.retainAll(demo);		
//		arr.removeAll(demo);
//		System.out.println(arr);
//		
//		
	}

}
