package randoTesting;

public class Parent {
	public static int b() {
		return 1;
	}


	public static void main(String[] args) {
		Child p = new Child();
		System.out.println(p.b());
	}
}
