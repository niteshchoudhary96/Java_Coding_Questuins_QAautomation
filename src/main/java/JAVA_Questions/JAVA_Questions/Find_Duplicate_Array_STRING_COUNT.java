package JAVA_Questions.JAVA_Questions;

import java.util.HashMap;
import java.util.Map;

public class Find_Duplicate_Array_STRING_COUNT {

	public static void main(String[] args) {
		
	String multi_names [] = {"hari","kripa","jai","hari","namo","radhe","jai"};	
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		
		for(String name: multi_names) {
			
			map.put(name,map.getOrDefault(name, 0)+1);
			}

		for(Map.Entry<String, Integer> entry:map.entrySet()) {
			
			if(entry.getValue()>=2) {
				System.out.println("name: "+entry.getKey()+" --count: "+entry.getValue());
			}
			
		}

	}

}
