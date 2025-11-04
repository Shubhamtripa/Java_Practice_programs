package sentence;

public class Convert_Each_First_Letter_To_UpperCase {
public static void main(String[] args) {
	String s="I am an engineer";
	String[] str=s.split(" ");
	for(int i=0;i<str.length;i++) {
		String sh=str[i];
		sh =Character.toUpperCase(sh.charAt(0))+sh.substring(1);
		System.out.print(sh+" ");
	}
}
}
