package JAVA_Questions.JAVA_Questions;

public class Reverse_String {

	public static void main(String[] args) {
		
		String name  = "Automation testing";
		
		
		String rev= "";
		
		for
		(int i=name.length()-1;i>=0;i--) {
			
			rev = rev +name.charAt(i);
			
			
			
		}System.out.println(rev);
		
		
		// Second way
		
		
		StringBuffer sb = new StringBuffer();
		sb.append(rev).reverse();
		System.out.println(sb);
		
		
		
		

	}

}
