package Sample_Java_Programs;

public class FirstAndLastInitial {

	public static void main (String [] args)
	{
		String name1 ="Bhavna Akolkar";
		String name2 ="Sanket Mankar";

		String[] n1 = name1.split(" "); //breaks the name into words
		String[] n2 = name2.split(" ");

		
		String firstInitial = n1[0].substring(0,1) +n1[n1.length-1].substring(0,1); //substring(0,1) extracts the first letter. n1[0] → first word
		String lastInitial = n2[1].substring(0,1) +n1[n2.length-1].substring(0,1);  //n1[n1.length-1] → last word
		
				
		System.out.println("Initial1:" +firstInitial );
		System.out.println("Initial2:" +lastInitial);
	}
}
