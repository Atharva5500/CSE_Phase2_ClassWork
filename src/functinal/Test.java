package functinal;

public class Test {
	public int maxi(int a,int b) {
	return a>b?a:b;	
	}

	public static void main(String[] args) {
		Maths m=Math::max;//static
		System.out.println(m.maximum(3, 7));
		
		Test t=new Test();
		Maths m1=t::maxi;//non static 
		System.out.println(m1.maximum(12, 90));
	}

}
