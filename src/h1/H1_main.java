package h1;

public class H1_main {
	public static void main(String[] args) {
		Bruch b1 = new Bruch(6, 3);
		Bruch b2 = new Bruch(2, 1);
		b1.shorten();
		b2.shorten();
		System.out.println("Gleicher Wert? " + b1.hasSameValueAs(b2));
	}
}
