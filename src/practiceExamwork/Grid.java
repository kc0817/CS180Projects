package practiceExamwork;
import java.util.Scanner;

public class Grid {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter grid side length: ");
		int n = sc.nextInt();
		
		System.out.println("There are " + recurSol(n-1, n-1) + " possible paths");
		
		sc.close();
	}
	
	public static long recurSol(int row, int col) {
		if(row + col <= 1) {
			return 1;
		}

		long l1 = (row > 0 ? recurSol(row - 1, col) : 0) + (col > 0 ? recurSol(row, col - 1) : 0);
		return l1;
	}
}
