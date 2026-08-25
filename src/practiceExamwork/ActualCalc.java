package practiceExamwork;
import java.util.Scanner;

public class ActualCalc {
	private class Node {
		private String value;
		private Node parent;
		// only for operators
		private Node left;
		private Node right;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("input math expression");
		System.err.print(">");
		
		String line = sc.nextLine();
		
		
	}
	
//	private static Node createAST(String data) {
//		String[] tokens = data.split(" ");
//		int cursor = 0;
//
//		
//	}

}
