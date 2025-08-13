package JAVA_Questions.JAVA_Questions;

import java.util.HashMap;
import java.util.Map;

public class Find_Duplicate_numbers_COUNT {

	public static void main(String[] args) {

		int number[] = { 1, 2, 3, 4, 3, 5, 6, 7, 3, 56, 8, 9, 3 };


		Map<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int num : number) {

			map.put(num, map.getOrDefault(num, 0) + 1);

		}System.out.println(map);

		

		
		
		
	}  
	
	
	
	
	

}
