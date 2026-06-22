package stream1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentDriver {
	
	public static void main(String[] args) {
		List<Student> sl=new ArrayList<Student>(
				List.of(new Student(1,"Sheela", "CSE", 'A'),
						new Student(2,"Shakila", "ECE", 'B'),
						new Student(3,"Munni", "CSE", 'A'),
						new Student(4,"Shilpa", "ECE", 'B'),
						new Student(5,"Atharva", "CSE", 'D'),
						new Student(3,"Munni", "CSE", 'A')));
		
		//find by id
		sl.stream()
		.filter((student)->{return student.id==5;})
		.forEach((st)->System.out.println(st));
		
		//find by sec
		List<Student> ll1=sl.stream()
		.filter((student)->student.sec=='A')
		.toList();
		System.out.println(ll1);
		
		//find by sec using collect
		List<Student> ll2=sl.stream()
				.filter((student)->student.sec=='A')
				.collect(Collectors.toList());
				
				System.out.println(ll2);
		
		
		List<Character> c=sl.stream()
				.filter((student)->student.sec=='A')
				.map((student)->student.sec)
				.toList();
				System.out.println(c);
		
		
		
		Map<String, Character> m=sl.stream()
				.filter((student)->student.sec=='A')
				.distinct()
				.collect(Collectors.toMap((key)->key.name, 
						(value)->value.sec));
				
				System.out.println(m);
	}

}
