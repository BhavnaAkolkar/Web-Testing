package Sample_Java_Programs;

public class ReverseStringUsingChar {

	public static void main(String[] args) {

		String str = "Mankar";
		
		char[] rev = str.toCharArray(); //Convert string to array
		
		for(int i=str.length()-1; i>=0; i--)
		{
			
			System.out.println(rev[i]);
		}
	}	

}
