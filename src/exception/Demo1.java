package exception;

public class Demo1 {
	
	public static void main(String[] args) {
		int age=17;
		
		if(age<18) {
			try {
			throw new InvalidAgeException("Age is Invalid");
			}catch(InvalidAgeException e) {
				e.printStackTrace();
			}
		}
		
		System.out.println("Welcome");
		
		
	}

}
