package JAVA_Questions.JAVA_Questions;

import java.util.Scanner;

public class Find_Leap_Year {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter lead year");
	int year =	sc.nextInt();
		
		if(year%4==0  && year%100!=0 ) {
			
			System.out.println("Leap year: "+year);
			
		}else {
			
			System.out.println("Not a leap year: "+year);
		}
		sc.close();
	}

}
