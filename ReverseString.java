package Sample_Java_Programs;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "Bhavna";
		String rev = " ";
		
		
     //   String rev = new StringBuilder(str).reverse().toString();

		for (int i=str.length()-1; i>=0; i-- )   //Start loop from last index → str.length()-1
		{   
		rev= rev+str.charAt(i);   

		}
               System.out.println("Reverse String:"  +rev);
	}

}
