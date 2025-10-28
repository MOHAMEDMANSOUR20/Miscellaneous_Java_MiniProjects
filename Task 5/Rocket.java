package task5;

public class Rocket implements SpaceShip {

	private int CW;

	public Rocket() {
		CW = 0;
	}

	public int CMWf() {
		return -1;
	}

	public double Costf() {
		return -2;
	}

	public int CWf() {
		return CW;
	}

	public boolean canCarry(Item item) {
		int ItWieght = item.ItemWieght();
		if (ItWieght + CW <= this.CMWf()) {
			return true;
		} else
			return false;
	}

	public void carry(Item item) {
		int ItWieght = item.ItemWieght();
		CW += ItWieght;
	}

	public boolean launch() {
		return true;
	}

	public boolean land() {
		return true;
	}

	public static void main(String[] args) {
		Item bomb = new Item("Bomb", 8001);
		Rocket r = new U1();
		boolean x = r.canCarry(bomb);
		System.out.println(x);
		System.out.println(r.CWf());
	}

}
