package Sample_Java_Programs;

public class CountWords {

	public static void main(String[] args) {

		String words = "Java Selenium Automation Testing";
		
		String[] arr = words.split(" ");
		
		System.out.println("CountWords:"  +arr.length);
	}

}
