package JAVA_Questions.JAVA_Questions;

import java.util.HashSet;
import java.util.Set;

public class Find_Duplicate_numbers {

	public static void main(String[] args) {
		
		
		int number [] = {1,2,3,4,3,5,6,7,3,56,8,9,3};
		
		Set<Integer> seen = new HashSet<Integer>();
		Set<Integer> Dup = new HashSet<Integer>();

		for(int num : number) {
			
			if(!seen.add(num)) {
			
				Dup.add(num);
				
			}
			
		}System.out.println("number: "+Dup);

	}

}
