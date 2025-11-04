package array;

public class Second_Maximum_Element_Array {
public static void main(String[] args) {
	int[] arr= {2,25,5,39,6,21};
	int max=Integer.MIN_VALUE;
	int smax=Integer.MIN_VALUE;
	
	for(int i =0;i<arr.length;i++) {
		if(arr[i]>max) {
			smax=max;
			max=arr[i];
		}
		else if(arr[i]>smax && arr[i]!=max) {
			smax=arr[i];
		}
	}
	System.out.println("max "+max);
	System.out.println("Second max "+smax);
	
}
}
