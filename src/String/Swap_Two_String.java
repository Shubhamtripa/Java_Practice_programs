package String;

public class Swap_Two_String {
public static void main(String[] args) {
	String str1 = "Apple";
	String str2="Mango";
//==========using 3rd String======
	/*String temp="";
	temp=str1;
	str1=str2;
	str2=temp;
	System.out.println(str1);
	System.out.println(str2);*/
//=========without using 3rd String=========
	System.out.println("==========Before Swaping=========== ");
	System.out.println("First String:- "+str1);
	System.out.println("Second String:- "+str2);
	
	str1+=str2;
	str2=str1.substring(0, str1.length()-str2.length());
	str1=str1.substring(str2.length());
	System.out.println("=========After Swaping==========");
	System.out.println("First String:- "+str1);
	System.out.println("Second String:- "+str2);
	
}
}
