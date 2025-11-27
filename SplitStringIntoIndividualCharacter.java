package Sample_Java_Programs;

public class SplitStringIntoIndividualCharacter {
	
	public static void main(String[] args) {
		
	String name = "Bhavna";
	
	char[] letters = name.toCharArray();  //toCharArray() converts the string into a char array.
	
	for(char c: letters)
	{
		System.out.println(c);  //Each character is printed one by one using a loop.
	}
	
	

}
}