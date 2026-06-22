package stringprogramms;

public class ReverseString {
	
	
	public static String reverse(String str) {
		char[] arr=str.toCharArray();
		int low=0;
		int high=arr.length-1;
		while(low<high) {
			char temp=arr[low];
			arr[low]=arr[high];
			arr[high]=temp;
			low++;
			high--;
		}
		str=new String(arr);
		return str;
	}
	
	public static void main(String[] args) {
		String s="Panimalar";
		
		System.out.println(reverse(s));
	}

}
