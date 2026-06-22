package functinal;

public class Driver {
	public static int addition(Calci c) {
		return c.add(13,14);
	}
	
	
	public static Calci task(Calci c) {
		int res=c.add(10, 20);//30
		return (a,b)->{
			return (a+b)*res;
		};
	}
	public static void main(String[] args) {
		Calci c=(a,b)->{
			return a+b;};
			
		Calci cc=task(c);
		
		System.out.println(cc.add(100, 100));
		
		
	}

}
