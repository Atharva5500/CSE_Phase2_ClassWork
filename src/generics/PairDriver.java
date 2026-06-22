package generics;

public class PairDriver {
	
	public static void main(String[] args) {
		Pair<String,Integer> p1=new Pair<>("Age",30);
		
		System.out.println(p1.getKey()+": "+p1.getValue());
		
		Pair<String,String> p2=new Pair<>("Name","Gulrez");
		System.out.println(p2.getKey()+": "+p2.getValue());
		
	}

}
