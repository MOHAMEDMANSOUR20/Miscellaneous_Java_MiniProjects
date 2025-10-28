package task5;

import java.io.File;
import java.util.Scanner;

public class Contact {
	final String name, email, phoneNumber;

	public Contact(String n, String e, String p) {
		name = n;
		email = e;
		phoneNumber = p;
	}

	public static void main(String[] args) throws Exception {
		File book = new File("cities.txt");
		boolean y = book.exists();
		System.out.println(y);
		Scanner input = new Scanner(book);
		int words = 0;
		while (input.hasNextLine()) {
			String word = input.nextLine();
			String[] lineWords = word.split(" ");
			words += lineWords.length;
		}
		System.out.println("The number of words in cities.txt is: " + words + ".");
	}

}
