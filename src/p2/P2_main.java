package p2;

public class P2_main {
	static public String shortenToLowerCase(String input, int shortenBy) {
		if (shortenBy>input.length()) {
			return " " ; 
		}
	int end = input.length()-shortenBy; 
	int start = 0; 
	String shortened = input.substring(start, end);
	return shortened.toLowerCase(); 
	}
public static void main (String[] args) {
	String input = "Hallo, Wie Geht Es Dir?"; 
	int shortenBy = 5; 
	System.out.print(shortenToLowerCase(input, shortenBy));
}
}
