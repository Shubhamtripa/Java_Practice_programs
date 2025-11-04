package array;

import java.util.Arrays;

public class Shift_All_Zeros_To_Left {
public static void main(String[] args) {
	int[] a = {1,0,3,0,5,0,8};
	int[] b = new int[a.length];  
	int index =a.length-1;
	for(int i=a.length-1;i>=0;i--) {
		if(a[i]!=0) {
			b[index--]=a[i];
		}
	}
	System.out.println(Arrays.toString(b));
	
}
}
