package JAVA_Questions.JAVA_Questions;

public class Find_missing_number {

	public static void main(String[] args) {
		
		 
		int number [] = {1,2,3,4,5,7};
		int sum =0;
		
		for(int i=0;i<=number.length-1;i++) {
			
		sum += number[i];
		}
		System.out.println(sum);
		
		int sum2 = 0;
		for(int j=1;j<=7;j++) {
			sum2+=j;
			
		}
		System.out.println(sum2);
		
		System.out.println(sum2-sum);
		

	}

}
