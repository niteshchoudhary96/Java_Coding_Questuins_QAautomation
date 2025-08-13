package JAVA_Questions.JAVA_Questions;

public class Reverse_numbner {

	public static void main(String[] args) {

		int num = 123456;

		int rev = 0;

		while (num != 0) {

			rev = rev * 10 + num % 10;

			num = num / 10;

		}
		System.out.println(rev);
		
		
		// Second way
		
		StringBuffer sb= new StringBuffer(String.valueOf(rev));
		sb.reverse();
		System.out.println(sb);
		
		
		
		// third way
		int nums = 123456;
		String n = Integer.toString(nums);
		
		StringBuffer sB= new StringBuffer();
		sB.append(n);
		sB.reverse();
		System.out.println(sB);
		
	}

}
