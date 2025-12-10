package p1;

public class P1_main {
	static public int getNumber(int a){
	return (a>42) ? 42 : 0; 
	}
	
public static void main (String[] args) {
	int a = 100;
	int t = getNumber(a); 
	System.out.print(t); 
}
}
