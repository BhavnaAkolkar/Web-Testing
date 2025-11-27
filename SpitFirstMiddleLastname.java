package Sample_Java_Programs;

public class SpitFirstMiddleLastname {
	
	public static void main(String[]args) {

	String name = "Bhavna Sanket Mankar";
	String[] arr = name.split(" ");  //split(" ") creates an array of 3 strings.
	
	System.out.println("FirstName:" +arr[0]);
	System.out.println("MiddleName:"+arr[1]);
	System.out.println("LastName:"+arr[2]);
	}
}
