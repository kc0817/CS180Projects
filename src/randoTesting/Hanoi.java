package randoTesting;

public class Hanoi {
	public static void main(String[] args) {
	}
	
	public static void moveDisks(int n, char from, char to, char temp) {
		if(n == 1)
			return;
		
		moveDisks(n - 1, from, temp, to);
		moveDisks(1, from, to, temp);
		moveDisks(n - 1, temp, to, from);
	}
}
