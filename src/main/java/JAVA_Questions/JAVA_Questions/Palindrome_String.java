package JAVA_Questions.JAVA_Questions;

public class Palindrome_String {

	public static void main(String[] args) {

		String name = "MOM", rev = "", originalname = name;

		for (int i = name.length() - 1; i >= 0; i--) {

			rev = rev + name.charAt(i);
		}
		if (rev.equals(originalname)) {
			System.out.println("Palindrome String: " + rev);

		} else {
			System.out.println("Normal String: " + rev);
		}

		// SECOND WAY

		String newname = "level";

		StringBuffer sb = new StringBuffer();
		sb.append(newname).reverse();
		if (newname.equals(sb.toString())) {

			System.out.println("Palindrome String: " + sb);

		} else {
			System.out.println("Normal String: " + sb);
		}

	}

}
