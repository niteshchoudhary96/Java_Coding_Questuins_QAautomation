package JAVA_Questions.JAVA_Questions;

public class Palindrome_Number {

	public static void main(String[] args) {
		
		
		int number = 12321;
		int Original_number = number;
		int rev =0;
		
		while (number!=0) {
			
			rev =rev*10+number%10;
			number=number/10;
		}
if(rev==Original_number) {
	
	System.err.println("Palindrome number :"+rev);
}
else {
	System.err.println("Normal number :"+rev);
}




// SECOND WAY




int num = 1001;

String n = Integer.toString(num);

StringBuffer sb = new StringBuffer();
sb.append(n).reverse();
if(n.equals(sb.toString())) {
	
	System.err.println("Palindrome number :"+sb);
	}
	else {
		System.err.println("Normal number :"+sb);
	}




// THIRD WAY


int newnum= 6226;

StringBuffer SB = new StringBuffer(String.valueOf(newnum) );
SB.reverse();
if(n.equals(sb.toString())) {
	
	System.err.println("Palindrome number :"+SB);
	}
	else {
		System.err.println("Normal number :"+SB);
	}




	}

}
