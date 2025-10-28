package task5;

import java.util.Scanner;

public class ContactsManager {
	int nu;
	Contact[] ff;

	public ContactsManager() {
		nu = 0;
		ff = new Contact[500];
	}

	public void addC(Contact r) {
		ff[nu] = r;
		nu++;
	}

	public Contact earch(String n) {
		for (int i = 0; i < nu; i++) {
			if (ff[i].name.equals(n))
				return ff[i];
		}
		return null;
	}

	public static void main(String[] args) {
		boolean b = false;
		Scanner input = new Scanner(System.in);
		int x = (int) (Math.random() * 100 + 1);
		System.out.println(" Guess a number btween 1 to 100!");
		int y = input.nextInt();
		for (int i = 8; i >= 0; i--) {
			if (x == y) {
				b = true;
				break;
			} else if (y > x) {
				System.out.println("Sorry, It is less than " + y);
				System.out.println("Be Careful, You have " + (i + 1) + " chanses!!");
				System.out.println("Guess again");
				y = input.nextInt();
			} else {
				System.out.println("Sorry, It is greater than " + y);
				System.out.println("Be Careful, You have " + (i + 1) + " chanses!!");
				System.out.println("Guess again");
				y = input.nextInt();
			}

		}
		if (b)
			System.out.println("Congratulations,You win!!!");
		else
			System.out.println("Game Over, Try again!!");

	}

}
