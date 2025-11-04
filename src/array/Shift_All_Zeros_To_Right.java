package array;

import java.util.Arrays;

public class Shift_All_Zeros_To_Right {
public static void main(String[] args) {
	//Array to Store all type of data
	Object[] cv= {1,"asd",null,1.5,true,'p',7845698.125489663};
	System.out.println("Array to Store all type of data:- "+Arrays.toString(cv));
	int[] a = {1,0,3,0,5,0,8};
	int[] b = new int[a.length];  
	int index =0;
	for(int i=0;i<a.length;i++) {
		if(a[i]!=0) {
			b[index++]=a[i];
		}
	}
	System.out.println(Arrays.toString(b));

String[] s= {null,"spiders","testing","java",null,null};	
String[] str = new String[s.length];
int index1=0;
for(int i=0;i<s.length;i++) {
	if(s[i]!=null) {
		str[index1++]=s[i];
	} 		
}
System.out.println(Arrays.toString(str));
}
}
