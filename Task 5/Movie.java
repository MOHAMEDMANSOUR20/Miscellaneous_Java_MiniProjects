package task5;

import java.io.File;
import java.util.Scanner;

public class Movie {
	private final String n;
	private char[] g;
	private char[] wr;
	private int chans;
	boolean s = true;

	public Movie(String name) {
		n = name;
		g = new char[n.length()];
		for (int i = 0; i < n.length(); i++)
			g[i] = '-';
		wr = new char[1];
		chans = 0;
	}

	public void under() {
		System.out.print("You are guessing: ");
		for (int i = 0; i < g.length; i++)
			System.out.print(g[i]);
		System.out.println("");
	}

	private void under(int k, char l) {

		for (int i = 0; i < n.length(); i++) {
			if (i == k)
				g[i] = l;

		}

	}

	private void wrong(char h) {
		boolean found = true;
		int o = wr.length;
		char[] f = new char[o];
		for (int i = 0; i < o; i++)
			if (wr[i] == h) {
				found = false;
				System.out.println("you guessed (" + h + ") before and it was wrong!!");
				break;
			}
		if (found) {
			if (s) {
				wr[0] = h;
				s = false;
			} else {
				for (int i = 0; i < o; i++)
					f[i] = wr[i];
				wr = new char[o + 1];
				for (int i = 0; i < o; i++)
					wr[i] = f[i];
				wr[o] = h;

			}
			chans++;
			System.out.print("You have guessed(" + chans + ") wrong letters: ");
			for (int i = 0; i < wr.length; i++)
				System.out.print(wr[i] + " ");
			System.out.println("");
		}

	}

	public boolean loose() {
		if (chans > 9) {
			System.out.println("Game Over!!!");
			return true;
		} else
			return false;
	}

	public boolean win() {
		for (int i = 0; i < n.length(); i++)
			if (n.charAt(i) != g[i])
				return false;
		System.out.println("You win!!");
		System.out.println("You have guessed '" + n + "' correctly");
		return true;
	}

	public void com(char l) {
		boolean found = true;
		for (int i = 0; i < n.length(); i++)
			if (n.charAt(i) == l) {
				this.under(i, l);
				found = false;
			}
		if (found) {
			this.wrong(l);
		} else {

			System.out.print("You are guessing: ");
			for (int i = 0; i < g.length; i++)
				System.out.print(g[i]);
			System.out.println("");
		}

	}

	public static void main(String[] args) throws Exception {
		File movie = new File("movies.txt");
		Scanner inp = new Scanner(movie);
		Scanner input = new Scanner(System.in);
		String g = inp.nextLine();
		while (inp.hasNextLine())
			g += ("MohamedMansour" + inp.nextLine());
		String[] G = g.split("MohamedMansour");
		int l = G.length;
		int f = (int) (Math.random() * l);
		String u = G[f];
		Movie n = new Movie(u);
		n.under();
		while (true) {
			System.out.println("Guess a letter:");
			String in = input.nextLine();
			char v = in.charAt(0);
			n.com(v);
			if (n.win())
				break;
			if (n.loose())
				break;
		}

	}

}
