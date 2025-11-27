package Sample_Java_Programs;

import java.util.Arrays;

public class FindSecondLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {10, 50, 30, 20};
		
		Arrays.sort(a);
		
		System.out.println(a[a.length - 2]);


	}

}
