package JAVA_Questions.JAVA_Questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Find_MAX_number {

	public static void main(String[] args) {
		int number[] = { 1, 2, 3, 4, 3, 5, 6, 7, 3, 56, 8, 9, 3 };

		Set<Integer> set = new HashSet<Integer>();

		for (int num : number) {

			set.add(num);
		}
		List<Integer> list = new ArrayList<Integer>(set);

		Collections.sort(list, Collections.reverseOrder());

//	Collections.sort(list);
//		Collections.reverse(list);

		System.out.println(list);
		int maxnum = Collections.max(list);
		int secnum = list.get(1);
		int minnum = Collections.min(list);
		System.out.println("MAX: " + maxnum);
		System.out.println("SEC: " + secnum);
		System.out.println("MIN: " + minnum);

		int num[] = { 1, 2, 3, 4, 3, 5, 6, 7, 3, 56, 8, 9, 3 };

		int max = num[0];
		int min = num[0];
		int sec = num[0];

		for (int i = 0; i < num.length; i++) {

			if (num[i] > max) {
				sec = max;
				max = num[i];
			}

			else if (num[i] > sec && num[i] != max) {
				sec = num[i];
			} else if (num[i] < min) {
				min = num[i];
			}

		}

		System.out.println("max: " + max);
		System.out.println("min: " + sec);
		System.out.println("min: " + min);
	}

}
