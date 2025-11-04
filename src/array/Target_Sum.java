package array;

import java.util.LinkedHashSet;

public class Target_Sum {
public static void main(String[] args) {
	System.out.println("============My Logic==============");
	int[] a= {0,1,2,5,7,9,8};
	int sum =9;
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a.length;j++) {
			if(a[i]+a[j]==sum && j>i) {
				System.out.println(a[i]+","+a[j]);
			}
		}
	}
	
	System.out.println("============His Logic==============");
	int[] b= {0,1,2,5,7,9,8};
	int TargetSum =9;
	LinkedHashSet<String> set =new LinkedHashSet<String>();
	for(int i=0;i<b.length;i++) {
		for(int j=i+1;j<a.length;j++) {
			if(a[i]+a[j]==TargetSum) {
				String sum1 =a[i]>a[j]?"("+a[j]+","+a[i]+")":"("+a[i]+","+a[j]+")";
				set.add(sum1);
			}
		}
	}
	System.out.println(set);
	}
}
