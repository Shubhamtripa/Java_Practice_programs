package String;

public class Longest_Binary_substring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String binary="011001000011101010101000111";
System.out.println("Length of Longest Sub String:- "+longest_Substring(binary,'0'));
	}

	public static int longest_Substring(String binary, char target) {
		int maxCount=0;
		int currentCount=0;
		for(int i=0;i<binary.length(); i++) {
			
			if(binary.charAt(i)==target) {
				currentCount++;
				if(currentCount>maxCount) {
					maxCount=currentCount;
				}
			}
			else
				currentCount=0;
		}
	
		return maxCount;
	}	
	
}
