package task5;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) throws Exception {
		Simulation u1 = new Simulation();
		Simulation u2 = new Simulation();
		ArrayList<Item> items1 = new ArrayList<Item>();
		ArrayList items2 = new ArrayList();
		ArrayList rockets1 = new ArrayList();
		ArrayList rockets2 = new ArrayList();
		double cost1, cost2;
		items1 = u1.loadItems("Phase-1.txt");
		items2 = u2.loadItems("Phase-1.txt");
		rockets1 = u1.loadU1(items1);
		rockets2 = u2.loadU2(items2);
		cost1 = u1.runSimulation(rockets1);
		cost2 = u2.runSimulation(rockets2);

		items1 = u1.loadItems("Phase-2.txt");
		items2 = u2.loadItems("Phase-2.txt");
		rockets1 = u1.loadU1(items1);
		rockets2 = u2.loadU2(items2);
		cost1 += u1.runSimulation(rockets1);
		cost2 += u2.runSimulation(rockets2);
		System.out.println("The total cost for U1 rockets is " + cost1);
		System.out.println("The total cost for U2 rockets is " + cost2);
		double min = Math.min(cost1, cost2);
		if (cost1 == cost2)
			System.out.println("Both of U1 and U2 have the same cost");
		else if (min == cost1)
			System.out.println("U1 is better than U2 !!!");
		else
			System.out.println("U2 is better than U1 !!!");
	}

}
