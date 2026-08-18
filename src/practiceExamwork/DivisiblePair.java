package practiceExamwork;
import java.util.Scanner;

public class DivisiblePair {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter an integer: ");
		int n = sc.nextInt();
		System.out.println("All divisible pairs are: ");
		for(int i = 2; i <= n; i++) {
			for(int j = 1; j < i; j++) {
				if(i % j == 0)
					System.out.printf("(%d, %d)%n", i, j);
			}
		}
		
		sc.close();
	}
}
