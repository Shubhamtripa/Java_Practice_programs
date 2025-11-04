package String;

public class Reverse_specific_word {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="shubham tripathi";
String[] s1 =s.split(" ");
for(int i=0;i<s1.length;i++) {
	if(s1[i].equals("tripathi")) {
		String str=s1[i];
		for(int j=str.length()-1;j>=0;j--) {
			System.out.print(str.charAt(j));
		}
	}
	else
		System.out.print(s1[i]+" ");
}
	}

}
