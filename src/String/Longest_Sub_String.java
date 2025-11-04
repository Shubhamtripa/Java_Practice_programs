package String;

import java.util.*;

public class Longest_Sub_String {

	public static void main(String[] args) {
		String input = "teststeste";
		System.out.println("Input String: " + input);
		System.out.println("Length of Longest Substring: " + lengthOfLongestSubstring(input));
		System.out.println("Longest SubString: " + LongestSubstring(input));
	}

	public static int lengthOfLongestSubstring(String s) {
		// HashSet to store unique characters in the current window
		Set<Character> set = new HashSet<>();
		int left = 0, maxLength = 0;

		for (int right = 0; right < s.length(); right++) {
			// If character already in set, shrink window from left
			while (set.contains(s.charAt(right))) {
				set.remove(s.charAt(left));
				left++;
			}
			// Add current character and update max length
			set.add(s.charAt(right));
			maxLength = Math.max(maxLength, right - left + 1);
		}

		return maxLength;
	}
//=============================================================================================================	    

	public static String LongestSubstring(String s) {
		Map<Character, Integer> map = new HashMap<>();
		int start = 0, max = 0, toStart = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (map.containsKey(ch) && map.get(ch) >= start) {
				start = map.get(ch) + 1;
			}
			map.put(ch, i);
			if (i - start + 1 > max) {
				max = i - start + 1;
				toStart = start;
			}
		}
		return s.substring(toStart, toStart + max);
	}
}