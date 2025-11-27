package Sample_Java_Programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OccuranceOfEachWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "India is a country India is a great country";

		List<String> list = Arrays.asList(s.split(" "));
		Set<String> set = new HashSet<>(list);

		for(String word : set){
		    System.out.println(word + " : " + Collections.frequency(list, word));


	}

}}
