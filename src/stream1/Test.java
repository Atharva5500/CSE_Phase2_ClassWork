package stream1;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {
	
	public static void main(String[] args) {
		List<Integer> list=List.of(28,90,100,12,14,131,114,16,17,23,12,14);
		List<String> names=List.of("Sheela","Shakila","Munni","Shilpa","Gulrez");
		
		Stream<Integer> stream=list.stream();
		
//		stream.forEach((num)->System.out.println(num));
		
//		Stream<Integer> s=stream.filter((num)->num%2==0);
//		
//		s.forEach((num)->System.out.println(num));
//		
//		Stream<String> stream2=names.stream();
//		
//		Stream<String> ss=names.stream();
//		Stream<Integer> ii=ss.map((nn)->nn.length());
//		
//		Stream<Integer> n=names.stream().map((a)->a.length());
//		n.forEach((num)->System.out.println(num));
		
		
		List<Integer> res=list.stream()
				.filter((num)->num%2==0)
				.map((num)->num*num)
				.collect(Collectors.toList());
		
		System.out.println(res);
		
		
		long co =list.stream()
				.filter((num)->num%2==0)
				.map((num)->num*num)
				.count();
		
		System.out.println(co);
		
		int sum=list.stream()
				.filter((num)->num%2==0)
				.map((num)->num*num)
				.reduce(1,(total,num)->total*num);
		
		System.out.println(sum);
		
		int min=list.stream()
				.filter((num)->num%2==0)
				.map((num)->num*num)
				.min((a,b)->b-a).get();
		
		System.out.println(min);
		
		
		List<Integer> res1=list.stream()
				.filter((num)->num%2==0)
				.map((num)->num*num)
				.sorted((a,b)->b-a)
				.collect(Collectors.toList());
		
		System.out.println(res1);
		
		List<Integer> res2=list.stream()
				.filter((num)->num%2==0)
				.map((num)->num*num)
				.sorted((a,b)->b-a)
				.distinct()
				.collect(Collectors.toList());
		
		System.out.println(res2);
		
	}
	
	

}
