package sentence;

public class Swap_First_With_Last_Word {
public static void main(String[] args) {
	String s ="I am Shubham";
	String[] str = s.split(" ");
	String temp="";
	temp=str[str.length-1];
	str[str.length-1]=str[0];
	str[0]=temp;
	for(String str1: str) {
		System.out.print(str1+" ");
	}
}
}
