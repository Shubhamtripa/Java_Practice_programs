package String;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Print_Non_Duplicate_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s ="aabbabca";
		LinkedHashMap<Character, Integer> hash = new LinkedHashMap<Character, Integer>();
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(hash.containsKey(ch)) {
				hash.put(ch, hash.get(ch)+1);
			}
			else
				hash.put(ch, 1);
		}
		System.out.println(hash);
		
		for(Entry<Character,Integer> map:hash.entrySet() ) {
			if(map.getValue()==1) {
				System.out.println(map.getKey()+" "+map.getValue());
			}
		}
	}

}
