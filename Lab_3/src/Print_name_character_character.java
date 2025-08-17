import java.util.Scanner;
public class Print_name_character_character {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your name:  ");
		String name = scanner.nextLine();
		System.out.println("\nYour name character by character:");
		for(int i = 0; i<name.length(); i++) {
			System.out.println(name.charAt(i));
		}
scanner.close();
	}

}
