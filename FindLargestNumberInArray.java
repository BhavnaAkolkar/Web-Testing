package Sample_Java_Programs;

public class FindLargestNumberInArray {
	
	public static void main(String[] args) {
		
		
		int[] a = {10, 30, 20, 50};
		int max = a[0];

		for(int n : a){
		    if(n > max) max = n;
		}
		System.out.println(max);
	}

}
