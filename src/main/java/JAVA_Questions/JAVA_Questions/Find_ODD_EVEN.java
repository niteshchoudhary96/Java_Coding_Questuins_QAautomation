package JAVA_Questions.JAVA_Questions;
import java.util.ArrayList;
import java.util.List;

public class Find_ODD_EVEN {

    public static void main(String[] args) {
        int[] numbers = { 1, 2, 45, 78, 34, 6 };

        List<Integer> evenList = new ArrayList<>();
        List<Integer> oddList = new ArrayList<>();

        for (int num : numbers) {
            System.out.println("=============================");
            if (num % 2 == 0) {
                evenList.add(num);
                System.out.println("EVEN Number : " + num);
            } else {
                oddList.add(num);
                System.out.println("ODD Number  : " + num);
            }
        }

        System.out.println("=============================");
        System.out.println("EVEN COUNT : " + evenList.size() + "\tODD COUNT : " + oddList.size());
        System.out.println("EVEN Numbers List : " + evenList);
        System.out.println("ODD Numbers List  : " + oddList);
    
}
}