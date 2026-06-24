package DSALinkedList;
import DSALinkedList.DoublyLinkedList.Node;
public class DlDriver {
	
	public static void main(String[] args) {
		DoublyLinkedList ddl=new DoublyLinkedList();
		ddl.add(0,100);
		ddl.addLast(300);
		ddl.add(0,200);
		ddl.addLast(500);
		ddl.add(2, 200);
		
		System.out.println(ddl);
	}

}
