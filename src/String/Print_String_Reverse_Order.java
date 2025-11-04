package String;

import java.util.Arrays;
import java.util.LinkedHashMap;

public class Print_String_Reverse_Order {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="I Love My India";
String[] str =s.split(" ");
for(int i= str.length-1; i>=0;i--) {
	
	System.out.print(str[i]+" ");
}
System.out.println();
//===============================================
for(int j=s.length()-1; j>=0;j--) {
	char ch=s.charAt(j);
	System.out.print(ch);
}
//==========================
System.out.println();

String temp= str[str.length-1];
str[str.length-1]=str[0];
str[0]=temp;
System.out.println(Arrays.toString(str));

//=================================================
System.out.println();
String s1=s.replace(" ","");
LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
for(int i=0;i<s1.length();i++) {
	char ch=s1.charAt(i);
	if(map.containsKey(ch)) {
		map.put(ch, map.get(ch)+1);
	}
	else
		map.put(ch, 1);
}
System.out.println(map);
//===============================================
int count=s1.length()-1;
for(int i=0;i<s.length();i++) {
	if(s.charAt(i)==' ') {
		System.out.print(" ");
	}
	else
		System.out.print(s1.charAt(count--));
	
}



	}	

}
