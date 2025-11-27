package Sample_Java_Programs;

import java.util.HashMap;
import java.util.Map;

public class OccuranceOfEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s = "selenium";
		Map<Character,Integer> map = new HashMap<>();

		for(char c : s.toCharArray()) {
		    map.put(c, map.getOrDefault(c, 0) + 1);
		}
		System.out.println(map);

	}

}
