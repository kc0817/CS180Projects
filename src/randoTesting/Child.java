package randoTesting;

public class Child extends Parent {
	public static void b() {
		
	}
	
	public int a;
	
	public static void main(String[] args) {
		Child.a();
		char a = 'a';
		System.out.println(a * 3);
	}
	
	public float f(int x) {
		return x * 4;
	}
}
