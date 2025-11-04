package String;

import java.util.LinkedHashSet;

public class Remove_Duplicates_String {
public static void main(String[] args) {
	String s ="aabbacdbe";
	LinkedHashSet<Character> set = new LinkedHashSet<Character>();
	
	for(int i=0;i<s.length();i++) {
		set.add(s.charAt(i));
	}
	System.out.println(set);
}
}
