package randoTesting;

import java.util.Iterator;

public class Fibonacci implements Iterator, Iterable {
	private int n;
	private int i;
	private int f1, f2;
	public Fibonacci(int n) {
		this.n = n;
		i = 0;
		f1 = 1;
		f2 = 1;
	}

	@Override
	public boolean hasNext() {
		return i < n;
	}

	@Override
	public Object next() {
		i++;
		if(i == 0 || i == 1) {
			return 1;
		}
		f2 += f1;
		f1 = f2 - f1;
		return f2;
	}

	@Override
	public Iterator iterator() {
		return this;
	}

}
