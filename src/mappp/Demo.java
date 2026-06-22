package mappp;

import java.util.HashMap;
import java.util.Map;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public class Demo {
	
	public static void main(String[] args) {
		HashMap<String, Integer> hm=new HashMap<String,Integer>();
		
		hm.put("Ritesh",24);
		hm.put("Gulrez",23);
		hm.put("Sheela",22);
		hm.put("Shakila",20);
		
		System.out.println(hm.get("Sheel"));
		System.out.println(hm.getOrDefault("sheela", -1));
		
		Set<Map.Entry<String,Integer>> entries =hm.entrySet();
		
		for(Map.Entry<String,Integer> e: entries) {
			System.out.println(e.getKey()+"->"+e.getValue());
		}
		System.out.println(hm);
		
		Stack<Character> s=new Stack<>();
		s.pop();
	}

}
