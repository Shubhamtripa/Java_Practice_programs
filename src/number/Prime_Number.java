package number;

public class Prime_Number {
public static void main(String[] args) {
	int a=0;
	boolean flag=true;
	if(a<2) {
		flag=false;
	}
	else {
	for(int i=2;i<a-1;i++) {
		if(a%i==0) {
			flag=false;
			break;
		}
	}
	}
	if(flag==true) {
		System.out.println(a+" is a Prime");
	}
		else {
			System.out.println(a+" is not a Prime");
	}
	
}
}
