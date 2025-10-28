package task5;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Simulation {

	private static int ConvertToInt(String number) {
		char[] digits = number.toCharArray();
		String[] cha = new String[10];
		int no = 0;
		for (int i = 0; i < 10; i++)
			cha[i] = "" + i;
		for (int j = 0; j < digits.length; j++)
			for (int k = 0; k < 10; k++)
				if (cha[k].charAt(0) == digits[j])
					no += (k * Math.pow(10, (digits.length - j - 1)));
		return no;
	}

	public ArrayList<Item> loadItems(String phase) throws Exception {
		File file1 = new File(phase);
		Scanner inp = new Scanner(file1);
		ArrayList<Item> items = new ArrayList<Item>();
		while (inp.hasNextLine()) {
			String line = inp.nextLine();
			String[] inf = line.split("=");
			int inf1 = ConvertToInt(inf[1]);
			Item item = new Item(inf[0], inf1);
			items.add(item);
		}
		return items;
	}

	public ArrayList<Rocket> loadU1(ArrayList<Item> items) {
		ArrayList<Rocket> rockets1 = new ArrayList<Rocket>();
		while (!items.isEmpty()) {
			Rocket rocket = new U1();
			for (int i = 0; i < items.size(); i++) {// Item item : items
				if (rocket.canCarry(items.get(i))) {
					rocket.carry(items.get(i));
					items.remove(items.get(i));
					i--;
				} else if (rocket.CWf() == rocket.CMWf())
					break;
			}
			rockets1.add(rocket);
		}
		return rockets1;
	}

	public ArrayList<Rocket> loadU2(ArrayList<Item> items) {
		ArrayList<Rocket> rockets2 = new ArrayList<Rocket>();
		while (!items.isEmpty()) {
			Rocket rocket = new U2();
			for (int i = 0; i < items.size(); i++) {
				if (rocket.canCarry(items.get(i))) {
					rocket.carry(items.get(i));
					items.remove(items.get(i));
					i--;
				} else if (rocket.CWf() == rocket.CMWf())
					break;
			}
			rockets2.add(rocket);
		}
		return rockets2;
	}

	public double runSimulation(ArrayList<Rocket> rockets) {
		double cost = 0;
		for (int i = 0; i < rockets.size(); i++) {// Rocket rocket : rockets
			cost += rockets.get(i).Costf();
			Rocket rocket = new Rocket();
			rocket = rockets.get(i);
			rockets.remove(rockets.get(i));
			i--;
			if (!(rocket.launch() && rocket.land()))
				rockets.add(rocket);
		}
		return cost;
	}

	public static void main(String[] args) {
		String x = "604";
		int y = ConvertToInt(x);
		System.out.println(y);
		ArrayList<String> f = new ArrayList<String>();
		f.add("iii");
		f.add("ffff");
		f.add("yyyy");
		System.out.println(f.get(1));
		f.remove("ffff");
		f.add("ffff");
		System.out.println(f.get(1));
		System.out.println(f.get(2));

	}

}
