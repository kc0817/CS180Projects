package practiceTestWork;

public class SumWorker implements Runnable{
	private int[] data;
	private int startI, endI;
	private ParallelSum parallelSum;
	
	public SumWorker(int[] data, int startI, int endI, ParallelSum parallelSum) {
		this.data = data;
		this.startI = startI;
		this.endI = endI;
		this.parallelSum = parallelSum;
	}
	
	@Override
	public void run() {
		long sum = 0;
		for(int i = startI; i < endI; i++)
			sum += data[i];
		parallelSum.add(sum);
	}

}
