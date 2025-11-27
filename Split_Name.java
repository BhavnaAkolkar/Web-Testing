package Sample_Java_Programs;

public class Split_Name {
	
	public static void main (String[] args)
	{
		String fullname = "Bhavna Akolkar";
		
		String[] parts = fullname.split(" ");
		
		System.out.println("FirstName:"      + parts[0]);
		System.out.println("LastName:"       + parts[1]);
	}

}
