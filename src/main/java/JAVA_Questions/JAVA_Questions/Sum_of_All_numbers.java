package JAVA_Questions.JAVA_Questions;

public class Sum_of_All_numbers {

	public static void main(String[] args) {

		int numbers = 12345;
		int sum = 0;

		while (numbers != 0) {

			sum = sum + numbers % 10;

			numbers = numbers / 10;

		}

		System.out.println(sum);

	}

}
