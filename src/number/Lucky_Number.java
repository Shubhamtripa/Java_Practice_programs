package number;

public class Lucky_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=1234;
while(num>9) {
	int sum=0;
	while(num>0) {
		sum=sum+num%10;
		num=num/10;
	}
	num=sum;
}
System.out.println("Lucky number is "+num);
	}

}
