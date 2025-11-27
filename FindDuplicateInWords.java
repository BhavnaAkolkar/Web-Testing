package Sample_Java_Programs;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateInWords {
	
	public static void main(String[] args) {
		
		String s = "Java Selenium Java TestNG Selenium";
		
		String[] arr = s.split(" ");
			
		Set<String> duplicates = new HashSet<>();

		for(int i=0;i<arr.length;i++)
		{
		    for(int j=i+1;j<arr.length;j++)
		    {
		        if(arr[i].equals(arr[j]))
		        {
		            duplicates.add(arr[i]);
		        }
		    }
		}
		System.out.println(duplicates);

	}

}
