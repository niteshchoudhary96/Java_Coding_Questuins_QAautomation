package JAVA_Questions.JAVA_Questions;



public class Find_FACTORIAL {
	
	
	public static void main(String[] args) {
        int number = 5;
        int factorial = 1;

        for (int i = number; i >= 1; i--) {
            factorial *= i;
        }

        System.out.println("Factorial of " + number + " is: " + factorial);
    }


}
