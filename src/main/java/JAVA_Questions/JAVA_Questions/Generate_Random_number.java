package JAVA_Questions.JAVA_Questions;

import org.apache.commons.lang3.RandomStringUtils;

public class Generate_Random_number {

	public static void main(String[] args) {
			// <!-- https://mvnrepository.com/artifact/org.apache.commons/commons-lang3 -->
		 char[] firstNumbers = {'9', '8', '7', '6'}; // Use character literals
	        char firstNumber = firstNumbers[(int)(Math.random() * firstNumbers.length)];

	        String num = RandomStringUtils.randomNumeric(9); // Generate 9 digits
	        String finalNumber = firstNumber + num;

	        System.out.println("Generated 10-digit number: " + finalNumber);

	}

}
