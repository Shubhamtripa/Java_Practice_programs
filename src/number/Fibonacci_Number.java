package number;

public class Fibonacci_Number {
public static void main(String[] args) {
	int a=0;
	int b=1,c=0;
	System.out.println(a);
	System.out.println(b);

	for(int i=0;i<3;i++) {
		c=a+b;
		a=b;
		b=c;
		System.out.println(c);
	}
	
}
}
