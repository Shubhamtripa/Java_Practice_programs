package String;

public class Reverse_String2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("======wajp to revers the string===========");		
String str ="My name is Shubham";
String rev="";
int len = str.length();
for(int i =len-1;i>=0;i--) {
	rev=rev+str.charAt(i);
}
System.out.println(rev);

//====================================================================================
System.out.println("======wajp to revers each word in string without changing position===========");

String str1 ="My name is Shubham";
String[] split = str1.split(" ");
for(String word : split) {
	String rev1 = "";
	for(int i = word.length()-1;i>=0;i--) {
		rev1 = rev1 + word.charAt(i);
	}
    System.out.print(rev1+" ");
}	

//====================================================================================
System.out.println();
System.out.println("======wajp to revers specific word===========");
String st="I am from Noida";
String[] split1 = st.split(" ");
for(String word: split1) {
	String rev2=word;
	if(word.equals("from")) {
		rev2="";
		for(int i=word.length()-1;i>=0;i--){
			rev2+=word.charAt(i);
		}
		System.out.print(rev2+" ");
	}
	else
		System.out.print(rev2+" ");
}
	}
}
