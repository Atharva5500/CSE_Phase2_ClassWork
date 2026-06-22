package functinal;

import java.time.LocalDate;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Demo1 {
	
	public static Calci test(Calci c) {
		int res=c.add(1, 2);
		return (a,b)->{
			System.out.println(res);
			return a;
			
		};
	}
	
	public static void main(String[] args) {
//		Predicate<Integer> p=(a)->a%2==0;
//		System.out.println(p.test(10));
//		System.out.println(p.test(11));
		
		Function<Integer, String> f=(a)->
		{
			if(a%2==0) return "Even";
			else return "Odd";	
		};
		System.out.println(f.apply(10));//Even
		System.out.println(f.apply(15));//Odd
		
		Consumer<Integer> c=(a)->System.out.println(a*a);
		c.accept(10);
		c.accept(25);
		
		Supplier<LocalDate> s=()->LocalDate.now();
				System.out.println(s.get());//2020-06-17
				System.out.println(s.get());
				System.out.println(s.get());
				System.out.println(s.get());
		
//		BiFunction<Double, Double, Double> biF=(a,b)->{
//			return a/b;
//		};
//		
//		System.out.println(biF.apply(12.0, 9.0));
		
		
	
		
		
		
	}

}
