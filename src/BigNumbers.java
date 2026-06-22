import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

public class BigNumbers {
	
	public static void main(String[] args) {
//		BigInteger a=BigInteger.valueOf(1);
////		System.out.println(a);
//		
//		BigInteger b=new BigInteger("123");
////		System.out.println(b);
//		
//		System.out.println(a.add(b));//124
//		System.out.println(a.subtract(b));//-122
//		System.out.println(a.multiply(b));//123
//		System.out.println(a.divide(b));//0
//		System.out.println(a.remainder(b));//123
//		System.out.println(Arrays.toString(a.divideAndRemainder(a)));//0,123
//		
		
		
//		double a=0.3;
//		double b=0.4;
//		System.out.println(b-a);
		
		BigDecimal a=new BigDecimal("0.3");
		BigDecimal b=new BigDecimal("0.4");
		
		System.out.println(b.subtract(a));
		
		BigDecimal c=new BigDecimal("2345678908.765434567890");
		BigDecimal d=new BigDecimal("234567890987.6543456789");
		BigDecimal ans=c.multiply(d);
		System.out.println(ans);
		
		
	}

}
