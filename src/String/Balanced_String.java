package String;

import java.util.ArrayList;

public class Balanced_String {
public static void main(String[] args) {
	String s="()({})[]()";
	ArrayList<Character> al = new ArrayList<Character>();
	for(int i=0;i<s.length();i++) {
		if(al.size()>0
				&& ((s.charAt(i)==')' && al.get(al.size()-1)=='(')
				||( s.charAt(i)=='}' && al.get(al.size()-1)=='{')
				|| (s.charAt(i)==']' && al.get(al.size()-1)=='['))){

			al.remove(al.get(al.size()-1));
		}
		else {
			al.add(s.charAt(i));
		}
	}
		if(al.isEmpty()) {	
			
			System.out.println(s+" is Balanced");
		}
		else
			System.out.println(s+" is not Balanced");
}
}
