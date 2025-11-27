package Sample_Java_Programs;

import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicatesInArray {

	public static void main(String[] args) {

		int[] arr = {1, 2, 3, 2, 4, 3};

		
		Set<Integer> set = new LinkedHashSet<>();

		for(int x : arr){
		    set.add(x);
		}
		
		System.out.println(set);

//        for(int i = 0; i < arr.length; i++){
//            for(int j = i + 1; j < arr.length; j++)
//            {
//                if(arr[i] == arr[j]){
//                    System.out.println("Duplicate: " + arr[i]);
	}


            

       
}

