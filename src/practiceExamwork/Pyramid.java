package practiceExamwork;
import java.util.Scanner;

public class Pyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the side of the square base for the pyramid: ");
		double a = sc.nextDouble();
		System.out.println("Enter the height for the pyramid: ");
		double h = sc.nextDouble();
		
		double S = a * (a + Math.sqrt(a * a + 4 * h * h));
		double V = a * a * h / 3;
		
		System.out.printf("side: %f, height: %f, surface area: %f, volume: %f", a, h, S, V);
		
		sc.close();
	}
}
