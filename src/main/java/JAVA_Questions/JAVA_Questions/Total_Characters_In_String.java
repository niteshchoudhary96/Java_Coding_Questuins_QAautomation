package JAVA_Questions.JAVA_Questions;

import java.util.HashMap;
import java.util.Map;

public class Total_Characters_In_String {

	public static void main(String[] args) {
		
		String name  = "Automation testing";
		name = name.replaceFirst("[^a-zA-Z]", "");
		System.out.println(name);
		char n[] = name.toCharArray();
		
		
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(char N : n) {
			
			map.put(N, map.getOrDefault(N,0)+1);
		}
		System.out.println(map.toString());

	}

}
