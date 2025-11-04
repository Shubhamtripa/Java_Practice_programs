package String;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str = "shubham";
String rev="";
int len = str.length();
System.out.println(len);
for(int i =len-1;i>=0;i--) {
	rev=rev+str.charAt(i);
}
System.out.println(rev);
//====================================================================================
System.out.println("=======without using second string==========");
for(int i =len-1;i>=0;i--) {
	System.out.print(str.charAt(i));
}
	}
}
