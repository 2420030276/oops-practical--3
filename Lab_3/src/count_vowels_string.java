import java.util.Scanner;
public class count_vowels_string {
public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String input = scanner.nextLine();
		int vowelCount = 0;
		String vowels = "aeiou";
		input = input.toLowerCase();
		for(int i = 0; i<input.length(); i++) {
			char ch = input.charAt(i);
		if(vowels.indexOf(ch) != -1) {
			vowelCount++;
		}
		}
		System.out.println("Number of vowels in the string: " + vowelCount);
		scanner.close();
}
}
