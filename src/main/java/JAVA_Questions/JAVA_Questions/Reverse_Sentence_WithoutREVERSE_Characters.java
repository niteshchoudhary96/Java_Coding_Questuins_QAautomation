package JAVA_Questions.JAVA_Questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Reverse_Sentence_WithoutREVERSE_Characters {

	public static void main(String[] args) {
		String sentence = "Automation is powerful";


		
		String Sentence[] = sentence.split(" ");
		
		List<String> list = new ArrayList<String>();
		
		
		for(String word : Sentence) {
			
			list.add(word);
			
		}
		Collections.reverse(list);
		System.out.println(list);
		
		  // Join reversed words with space
        String reversedSentence = String.join(" ", list);
        System.out.println(reversedSentence);

		

	}

}
