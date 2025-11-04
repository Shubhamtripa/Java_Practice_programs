package String;

import java.util.ArrayList;

public class Sum_of_Numbres_String {
public static void main(String[] args) {
	String str = "a5bc123";
	int sum=0;
	
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		
		if(ch>='0'&&ch<='9') {
			sum=sum+ch-48;
		}
	}
	System.out.println(sum);
	

	        ArrayList<Integer> list =new  ArrayList<Integer>();
	        list.add(10);
	        list.add(5);
	        list.add(9);
	        list.add(15);
	        list.add(1);
	        
	        for(int i=0;i<list.size();i++){
	            
	            for(int j=0;j<list.size()-1-i;j++){
	                if(list.get(j)>list.get(j+1)){
	                int temp =list.get(j);
	               list.set(j,j+1);
	               list.set(j+1, temp);
	                
	                }
	            }
	           
	        }
	        System.out.println(list);
	    
}
}
