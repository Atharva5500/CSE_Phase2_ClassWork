package generics;

import java.util.ArrayList;

public class Demo {
	
	public static void main(String[] args) {
		
		
		Box<String> b=new Box("Sheela");
		
		String s=(String)b.getValue();
		
//		Interger s=(Integer)b.getValue();//CTE(Type Safe)
		
		
		
	}

}
