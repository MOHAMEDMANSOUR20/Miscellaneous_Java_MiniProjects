package task5;

public class U1 extends Rocket {
	private static final int CMW = 8000;
	private static final double cost = 100e6;
	private static final int RW = 10000;
	private static final double ChE = 0.05;
	private static final double ChC = 0.01;

	public U1() {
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
		Rocket u = new U1();
		for (int i = 0; i < 20; i++)
			System.out.println(u.land());

	}

}
