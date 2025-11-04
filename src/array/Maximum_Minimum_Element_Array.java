package array;

public class Maximum_Minimum_Element_Array {
public static void main(String[] args) {
	 int[] arr = {1,4,6,9,2};
	 int min = arr[0]; 
	 int max =arr[0];
	 for(int i=0;i<arr.length;i++) {
		 if(arr[i]>max) {
			 max=arr[i];
		 }
		 if(arr[i]<min) {
			 min=arr[i];
		 }
	 }
	 System.out.println("Minimum: "+min);
	 System.out.println("MAximum:  "+max);
}
}
