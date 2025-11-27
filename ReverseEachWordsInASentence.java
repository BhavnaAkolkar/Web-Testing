package Sample_Java_Programs;

public class ReverseEachWordsInASentence {

	public static void main(String[] args) {
		String s = "I love India";
		String[] arr = s.split(" ");

		for(String w : arr){
		    System.out.print(new StringBuilder(w).reverse().toString() + " ");

	}
}
}