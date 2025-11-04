package String;

public class Palindrome_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "moM";
		String rev="";
		int len = str.length();
		System.out.println(len);
		for(int i =len-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
		if(rev.equalsIgnoreCase(str)) {
			System.out.println("String is palindrome");
		}
		else
			System.out.println("String is not a palindrome");

	}

}
