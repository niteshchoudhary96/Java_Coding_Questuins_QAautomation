package JAVA_Questions.JAVA_Questions;

import java.util.ArrayList;
import java.util.List;

public class Find_PRIME_Number {

	public static void main(String[] args) {
		  int[] numbers = { 1, 2, 45, 78, 34, 6 };
		  
		   List<Integer> prime = new ArrayList<>();
	        List<Integer> Notprime = new ArrayList<>();
		  
		  for (int num:numbers) {
			  
			  if(num%2==0) {
				  Notprime.add(num);
				  System.out.println("number is not prime :"+num);
				  
			  }
			  else {
				  
				  prime.add(num);
				  System.out.println("number is prime: "+num);
			  }
			  
			  
			  
		  }System.out.println("Prime number: "+prime);
		  System.out.println("Not prime :"+Notprime);
		  
		  

	}

}
