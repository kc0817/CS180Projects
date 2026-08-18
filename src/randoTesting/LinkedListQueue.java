package randoTesting;

public class LinkedListQueue {
	private class Node {
		private Node behind;
		private int val;
		public Node(Node behind, int val) {
			this.behind = behind;
			this.val = val;
		}
	}
	
	private Node front = null;
	private Node back = null;
	
	public boolean isEmpty() {
		return front == null;
	}
	public void add(int value) {
		Node n = new Node(null, value);
		if(back != null) 
			back.behind = n;
		else
			front = back = n;
	}
	public int remove() {
		if(front == null)
			throw new RuntimeException("queue is empty");
		
		int val = front.val;
		front = front.behind;
		if(front == null)
			back = null;
		
		return val;
	}
	public int peek() {
		return front.val;
	}
}
