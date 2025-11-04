package String;

public class Triplet_And_Quardrant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        String s = "1100222999943555800000";
		        int tripletCount = 0;
		        int quadCount = 0;

		        for (int i = 0; i < s.length() - 2; i++) {
		            char ch = s.charAt(i);

		            // check for triplet (3 same consecutive digits)
		            if (ch == s.charAt(i + 1) && ch == s.charAt(i + 2)) {
		                tripletCount++;

		                // check if it’s actually a quadrant (4 consecutive)
		                if (i + 3 < s.length() && ch == s.charAt(i + 3)) {
		                    quadCount++;
		                    i = i + 3; // skip next 3 chars to avoid overlap
		                } else {
		                    i = i + 2; // skip next 2 chars for triplet
		                }
		            }
		        }

		        System.out.println("Number of Triplets: " + tripletCount);
		        System.out.println("Number of Quadrants: " + quadCount);
		    }
}
