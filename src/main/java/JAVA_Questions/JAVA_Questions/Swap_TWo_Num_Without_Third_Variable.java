package JAVA_Questions.JAVA_Questions;

public class Swap_TWo_Num_Without_Third_Variable {

	public static void main(String[] args) {
		
		int a= 10;
		int b= 20;
		
		a = a+b;
		b=a-b;
		a=a-b;
		
		System.out.println(a+"  \t  "+b);
		
		
	}

}
