package practiceTestWork;

public class ParallelSum {
	private long total;
	
	public synchronized void add(long amount) {
		total += amount;
	}
	public synchronized long getTotal() {
		return total;
	}
	
	public static void main(String[] args) {
		int[] list = new int[1000];
		for(int i = 0; i < list.length; i++)
			list[i] = i + 1;
		
		ParallelSum ps = new ParallelSum();
		
		Thread t1 = new Thread(new SumWorker(list, 0, 250, ps));
		Thread t2 = new Thread(new SumWorker(list, 250, 500, ps));
		Thread t3 = new Thread(new SumWorker(list, 500, 750, ps));
		Thread t4 = new Thread(new SumWorker(list, 750, 1000, ps));
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
		try {
			t1.join();
			t2.join();
			t3.join();
			t4.join();
			
			System.out.println("total: " + ps.getTotal());
		} catch(InterruptedException e) {
			System.out.println("sum worker thread interrupted; stopping program");
		}
;		
	}
}
