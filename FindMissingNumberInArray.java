package Sample_Java_Programs;

public class FindMissingNumberInArray {

	public static void main(String[] args) {
		
		int[] a = {1,2,4,5};
		int n = 5;
		int sum = n*(n+1)/2; // 15

		int actual = 0;
		for(int x : a) actual += x;

		System.out.println(sum - actual);

	}
}
