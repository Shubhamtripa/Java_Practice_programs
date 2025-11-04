package String;

import java.util.Arrays;

public class String_Are_Anagrams {
public static void main(String[] args) {
	String str1="Read";
	String str2="Dear";
	
	if(str1.length()==str2.length()) {
		
			char[] ch1=str1.toLowerCase().toCharArray();
			char[] ch2=str2.toLowerCase().toCharArray();
			
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			if(Arrays.equals(ch1, ch2)) {
				System.out.println(str1+" and "+str2+" are an Anagrams");
			}
			else
				System.out.println(str1+" and "+str2+" are not an Anagrams");
	}
	else
		System.out.println(str1+" and "+str2+" are an Anagrams");
}
}
