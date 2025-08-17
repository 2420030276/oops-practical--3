import java.util.Scanner;
public class Java_palindrome_stringbuilder {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a string to check for palindrome: ");
		String input = scanner.nextLine();
		
		
		String cleaned = input.replaceAll("\\s+", "").toLowerCase();
				StringBuilder sb = new StringBuilder(cleaned);
				String reversed = sb.reverse().toString();
				if(cleaned.equals(reversed)) {
					System.out.println(" The string is a palindrome.");
				} else {
System.out.printf("The string is not a palindrome.");
				}
				scanner.close();
	}
}
