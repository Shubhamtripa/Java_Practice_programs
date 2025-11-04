package String;

public class Find_All_Possible_SubString {
public static void main(String[] args) {
	String s ="sum";
	
	for(int i =0;i<s.length();i++) {
		for(int j=i+1 ;j<=s.length();j++) {
			System.out.println(s.substring(i, j));
				
		}
	}
	// ======= Print String which have 2 0r more character
	System.out.println("Print String which have 2 0r more character");
	for (int i = 0; i < s.length(); i++) {
		for (int j = i + 1; j <= s.length(); j++) {
			String str = s.substring(i, j);
			if (str.length() >= 2) { 
				System.out.println(str);
			}
		}
	}
		
//=======Print All possible SubString which are Palindrome
	System.out.println("Print All possible SubString which are Palindrome");
	for(int i =0;i<s.length();i++) {
		for(int j=i+1 ;j<=s.length();j++) {
			String str1=s.substring(i, j);
			String str2= new StringBuilder(str1).reverse().toString();
			if(str1.equals(str2)) {
				System.out.println(str1+" ");
			}
		}
	}
//=============Print the highest length subString
	System.out.println("Print the highest length subString");
	String st="java";
	int length=0;
	String st3="";
	for(int i=0;i<st.length();i++) {
		for(int j=i+1;j<=st.length();j++) {
			String st1=st.substring(i, j);
			String st2=new StringBuilder(st1).reverse().toString();
			if(st1.equals(st2)&& (length< st1.length())) {
				length=st1.length();
				st3=st1;
			}
		}
	}
System.out.println(st3);
	}

}
