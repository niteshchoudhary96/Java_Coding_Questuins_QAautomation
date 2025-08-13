package JAVA_Questions.JAVA_Questions;

public class FInd_FIBONACCI_Series {
	
	public static void main(String [] args) {
		
		int a=0;
		int b=1;
		int c;
		int i;
		 System.out.print(a+" "+b);
		for(i=0;i<=5;i++) {
			
			 c =a+b;
			 System.out.print(" "+c);
			 a=b;
			 b=c;
			
		}
		
		
		
		
	}

}
