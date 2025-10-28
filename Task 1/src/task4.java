import java.util.Scanner;

public class task4 {

	public static void main(String[] args) {
		Scanner inp = new Scanner(System.in);
		System.out.println("Enter the length of the first array !");
		int i = inp.nextInt();
		System.out.println("Enter the length of the second array !");
		int z = inp.nextInt();
		int x[];
		int y[];
		int S[];
		x = new int[i];
		y = new int[z];
		S = new int[i + z];
		System.out.println("Enter the first array!! ");
		for (int k = 0; k <= x.length - 1; k++) {
			x[k] = inp.nextInt();
		}
		System.out.println("Enter the second array!! ");
		for (int k = 0; k <= y.length - 1; k++) {
			y[k] = inp.nextInt();
		}

		int c = 0;
		for (int t = 0; t <= i + z - 1; t++) {
			if (t <= x.length - 1) {
				S[t] = x[t];
			} else {
				S[t] = y[c];
				c++;
			}
		}
		for (int r = 0; r <= i + z - 2; r++) {
			for (int v = 0; v <= i + z - 2; v++) {
				int d;
				if (S[v] >= S[v + 1]) {
					d = S[v + 1];
					S[v + 1] = S[v];
					S[v] = d;
				}
			}
		}
		System.out.println(" The new sorted array in ascending order is :");
		System.out.print("[ " + " \t ");
		for (int g = 0; g <= i + z - 1; g++) {
			System.out.print(+S[g] + " \t ");
		}
		System.out.print("]" + " \t ");

	}
}