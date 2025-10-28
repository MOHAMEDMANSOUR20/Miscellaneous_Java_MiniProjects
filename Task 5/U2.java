package task5;

public class U2 extends Rocket {
	private static final int CMW = 11000;
	private static final double cost = 120e6;
	private static final int RW = 18000;
	private static final double ChE = 0.04;
	private static final double ChC = 0.08;

	public U2() {
		super();
	}

	public int CMWf() {
		return CMW;
	}

	public double Costf() {
		return cost;
	}

	private double probabiltyE() {
		int CaWieght = this.CWf();
		return ChE * (CaWieght / CMW) * 100;
	}

	private double probabiltyC() {
		int CaWieght = this.CWf();
		return ChC * (CaWieght / CMW) * 100;
	}

	public boolean launch() {
		double ran = Math.random() * 100;
		if (ran < this.probabiltyE())
			return false;
		else
			return true;
	}

	public boolean land() {
		double ran = Math.random() * 100;
		if (ran < this.probabiltyC())
			return false;
		else
			return true;
	}

	public static void main(String[] args) {
		Rocket u = new U2();
		Item item = new Item("m", 11000);
		u.carry(item);
		for (int i = 0; i < 20; i++) {
			System.out.println(u.land() + " ");

		}

	}

}
