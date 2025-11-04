package number;

public class Denomination_Of_Currency {
public static void main(String[] args) {
	int[] curr = {500,200,100,50,20,10,5,2,1};
	int amt=280;
	for(int i=0;i<curr.length;i++) {
		int deno =amt/curr[i];
		System.out.println(curr[i]+"-"+deno);
		amt=amt%curr[i];
	}
}
}
