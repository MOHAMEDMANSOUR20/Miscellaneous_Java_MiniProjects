package task5;

import java.util.ArrayList;

public class Test {
	public static String makeGood(String s) {
		String[] h = s.split("");
		ArrayList<String> H = new ArrayList<String>();
		for (int i = 0; i < h.length; i++)
			H.add(h[i]);
		for (int i = 0; i < H.size() - 1; i++) {
			if (H.get(i).equals(H.get(i + 1)))
				continue;
			else if (H.get(i).toLowerCase().equals(H.get(i + 1)) || H.get(i).toUpperCase().equals(H.get(i + 1))) {
				H.remove(i);
				H.remove(i);
				if (i == 0)
					i--;
				else
					i -= 2;
			}
		}
		s = "";
		for (int i = 0; i < H.size(); i++)
			s += H.get(i);
		return s;
	}

	public static void main(String args[]) {
		String e = "s";
		System.out.println(makeGood(e));

	}
}
