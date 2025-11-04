package String;

public class Find_Alphabets_Numbers_IN_String {
public static void main(String[] args) {
	String str="*-abc12!#AX";
	int num=0;
	int alph=0;
	int special=0;
	for(int i=0;i<str.length();i++) {
		char ch = str.charAt(i);
		if(ch>='0'&&ch<='9') {
			num++;
		}
		else if((ch>='a'&&ch<='z')||(ch>='A'&&ch<='Z') ){
			alph++;
		}
		else
			special++;
	}
	System.out.println("number: "+num);
	System.out.println("alphabets: "+alph);
	System.out.println("special character: "+special);
}
}
