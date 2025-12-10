package h1;

public class Bruch {
	int zaehler;
	int nenner;

	Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}

	private int ggt(int x, int y) {
		int a = Math.abs(x);
		int b = Math.abs(y);

		if (b > a) {
			b = Math.abs(x);
			a = Math.abs(y);
		}

		if (b == 0) {
			return a;
		}

		int r = a % b;
		while (r != 0) {
			a = b;
			b = r;
			r = a % b;
		}
		return b;
	}

	public void shorten() {
		int g = ggt(zaehler, nenner);
		int zaehlerNeu = zaehler / g;
		int nennerNeu = nenner / g;
		System.out.println("gekürzter Bruch: " + zaehlerNeu + "/" + nennerNeu);
	}

	public boolean hasSameValueAs(Bruch b) {
		if (this.zaehler * b.nenner == this.nenner * b.zaehler) {
			return true;
		} else
			return false;

	}
}
