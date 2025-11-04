package number;

public class Swap_Two_Numbers_Without_Extra_Variables {
public static void main(String[] args) {
	int a=10;
	int b=20;
	a=a+b;
	b=a-b;
	a=a-b;
	System.out.println("a: "+a);
	System.out.println("b: "+b);
}
}
