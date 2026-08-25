package practiceExamwork;

public class MyArrayList<T> {
	private T[] arr;
	private int maxSize;
	private int curSize;
	
	public MyArrayList() {
		maxSize = 100;
		curSize = 0;
		
		arr = (T[]) new Object[maxSize];
	}
	
	public T get(int i) {
		if(i < 0 || i >= curSize)
			throw new IndexOutOfBoundsException("i is out of bounds");
		
		return arr[i];
	}
	
	public void add(T t) {
		if(curSize == maxSize)
			doubleArr();
		arr[curSize++] = t;
	}
	
	public void set(T t, int i) {
		if(i < 0 || i >= curSize)
			throw new IndexOutOfBoundsException("i is out of bounds");
		
		for(int j = curSize-1; j >= i; j--)
			arr[j+1] = arr[j];
	}
	
	public void remove(int i) {
		if(i < 0 || i >= curSize)
			throw new IndexOutOfBoundsException("i is out of bounds");
		
		for(int j = i; j < curSize - 1; j++)
			arr[j] = arr[j + 1];
		curSize--;
	}
	
	private void doubleArr() {
		maxSize *= 2;
		arr = (T[]) new Object[maxSize];
	}
	
	public int size() {
		return curSize;
	}
}
