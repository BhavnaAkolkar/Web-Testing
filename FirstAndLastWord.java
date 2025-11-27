package Sample_Java_Programs;

public class FirstAndLastWord {
	
    public static void main(String[] args) {
        String name = "Bhavna Abhyant Akolkar Sanket Mankar";

        String[] arr = name.split(" ");

        System.out.println("First Word: " + arr[0]);
        System.out.println("Last Word: " + arr[arr.length - 1]);
    }

}
