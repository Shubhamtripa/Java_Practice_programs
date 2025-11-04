package sentence;

import java.util.Arrays;

public class Reverse_Each_Word_String {
public static void main(String[] args) {
	String s="I am a Student";
	String[] split =s.split(" ");
	System.out.println(Arrays.toString(split));
	for(int i=split.length-1;i>=0;i--) {
		System.out.print(split[i]+" ");
	}
}
}
