package stream1;

import java.util.Objects;

public class Student {
	
	int id;
	String name;
	String dep;
	char sec;
	public Student(int id, String name, String dep, char sec) {
		super();
		this.id = id;
		this.name = name;
		this.dep = dep;
		this.sec = sec;
	}
	@Override
	public int hashCode() {
		return Objects.hash(dep, id, name, sec);
	}
	@Override
	public boolean equals(Object obj) {
		Student other = (Student) obj;
		return Objects.equals(dep, other.dep) && id == other.id && Objects.equals(name, other.name) && sec == other.sec;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", dep=" + dep + ", sec=" + sec + "]";
	}
	
	
	

}
