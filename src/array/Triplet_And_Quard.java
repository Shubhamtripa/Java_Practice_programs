package array;

public class Triplet_And_Quard {
public static void main(String[] args) {
	int[] a= {0,1,3,3,3,3,0,2,2,2,5,4,0,0,0,0,0,1,1,1,6,5};
	System.out.println("Number of triplet : "+triplet(a));
	System.out.println("Number of Quard : "+quard(a));
}
public static int triplet(int []n) {
	int triplet=0;
	for(int i=0;i<n.length-3;i++) {
		if(n[i]==n[i+1] && n[i]==n[i+2]) {
			triplet++;
			i+=2;
		}
	}
	return triplet;
}
public static int quard(int []n) {
	int quar=0;
	for(int i=0;i<n.length-4
			;i++) {
		if(n[i]==n[i+1] && n[i]==n[i+2] && n[i]==n[i+3]) {
			quar++;
			i+=3;
		}
	}
	return quar;
}
}
