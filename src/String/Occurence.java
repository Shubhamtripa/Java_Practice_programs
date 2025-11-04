package String;

import java.util.LinkedHashMap;

public class Occurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s  ="aabbadbac";
LinkedHashMap<Character,Integer> map = new LinkedHashMap<Character, Integer>();
for(int i=0;i<s.length();i++) {
	char ch=s.charAt(i);
	if(map.containsKey(ch)) {
		map.put(ch, map.get(ch)+1);
	}
	else
		map.put(ch, 1);
}
System.out.println(map);
	}

}
