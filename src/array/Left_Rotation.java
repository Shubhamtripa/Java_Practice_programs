package array;

import java.util.Arrays;

public class Left_Rotation {
public static void main(String[] args) {
	int[] a = {1,2,3,4,5};
	System.out.println("================IT will rotate array One time=============");
	int temp=a[0];
	for(int i=0;i<a.length-1;i++) {
		a[i]=a[i+1];
	}
	a[a.length-1]=temp;
	System.out.println(Arrays.toString(a));
	System.out.println("================IT will rotate array till given condition time=============");
	int[] arr = {1,2,3,4,5};
	for(int j=0;j<arr.length-1;j++) {
		int temp2=arr[0];
		for(int i=0;i<arr.length-1;i++) {
			arr[i]=arr[i+1];
		}
		arr[arr.length-1]=temp2;
		
	}System.out.println(Arrays.toString(arr));
}
}
