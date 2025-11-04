package number;

public class Palindrome {
public static void main(String[] args) {
	int num =242;
	int rev = 0;
	int actNum=num;
	while(num>0) {
		rev=rev*10+(num%10);
		num/=10;
	}
if(rev==actNum) {
	System.out.println(actNum+" is palindrome");
}
else
	System.out.println(actNum+" is not a palindrome");
}
}
