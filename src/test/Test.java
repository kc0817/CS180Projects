package test;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.Serializable;

public class Test implements Serializable {
	public static void main(String[] args) {
		try (
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("oosTest"));
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream("oosTest"));
		) {
			Test test = new Test(12);
			oos.writeObject(test);
			test.hi();
			oos.flush();
			
			Test test2 = (Test) ois.readObject();
			System.out.println(test2.hi());
			
		} catch(IOException e) {
			System.out.println("error in oos or ois instantiation");
		} catch(ClassNotFoundException e) {
			System.out.println("could not read test object from file");
		}
	}
	
	private int hi;
	
	public Test(int i) {
		hi = i;
	}
	
	private int hi() {
		return hi++;
	}
}
