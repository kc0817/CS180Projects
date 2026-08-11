package practiceTestWork;
import java.io.*;

public class SalesReport {
	public static double parseAmount(String line) throws BadException {
		String[] tokens = line.split(",");
		try {
			return Double.parseDouble(tokens[1]) * Double.parseDouble(tokens[2]);
		} catch(Exception e) {
			throw new BadException("invalid line");
		}
	}
	
	public static void main(String[] args) {
		BufferedReader br = null;
		PrintWriter pr = null;
		try {
			br = new BufferedReader(new FileReader("sales.txt"));
			pr = new PrintWriter("report.txt");
			
			String line = br.readLine();
			int lineNumber = 0;
			while(line != null) {
				lineNumber++;
				try {
					double amt = parseAmount(line);
					pr.format("$%.2f", amt);
				} catch(BadException e) {
					pr.write("print skipping line " + lineNumber);
				}
			}
		}
		catch(FileNotFoundException e) {
			System.out.println("sales.txt not found");
		}
		catch(IOException e) {
			System.out.println("error reading sales.txt");
		} finally {
			if(br != null)
				try {
					br.close();
				} catch (IOException e) {
					System.out.println("error closing sales.txt");
				}
			if(pr != null)
				pr.close();
		}

	}
}
