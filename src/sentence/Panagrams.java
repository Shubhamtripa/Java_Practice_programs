package sentence;

import java.util.HashSet;

public class Panagrams {
public static void main(String[] args) {
	String s ="The quick brown fox jumps over the lazy dog";
	String s1=s.toLowerCase();
	HashSet<Character> set = new HashSet<Character>();
	for(int i=0;i<s1.length();i++) {
		char ch =s1.charAt(i);
		if(Character.isAlphabetic(ch)) {
			set.add(ch);
		}
	}
	if(set.size()==26) {
		System.out.println("String is Panagrams.");
	}
	else
		System.out.println("String is not Panagrams.");
}
}
