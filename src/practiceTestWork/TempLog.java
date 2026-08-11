package practiceTestWork;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class TempLog {
	public static double parseTemp(String line) throws SensorException {
		double temp;
		try {
			temp = Double.parseDouble(line);
		} catch(NumberFormatException e) {
			throw new SensorException(line + " is not a number");
		}
		if(temp < -273.15)
			throw new SensorException("temp muyst be above absolute zero: " + line);
		return temp;
		
	}
	
	public static void main(String[] args) {
		try (
			Scanner sc = new Scanner(new File("temps.txt"));
			PrintWriter pr = new PrintWriter("summary.txt");
		) {
			ArrayList<Double> temps = new ArrayList<>();
			
			while(sc.hasNext()) {
				try {
					temps.add(parseTemp(sc.next()));
				} catch(SensorException e) {
					System.out.println("bad reading: " + e.getMessage());
				}
			}
			
			System.out.println("num valid readings: " + temps.size());
			// other syso lines here
			
			pr.write("num valid temps: " + temps.size());
			
		} catch(FileNotFoundException e) {
			System.out.println("temps.txt not found");
		}
	}
}
