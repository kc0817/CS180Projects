package randoTesting;

public class LinkedListStack {
	private class Node {
		private int value;
		private Node link;
		public Node(int value, Node link) {
			this.value = value;
			this.link = link;
		}
	}
	
	private Node head = null;
	
	public boolean isEmpty() {
		return head == null;
	}
	
	public void push(int val) {
		Node n = new Node(val, head);
		head = n;
	}
	
	public int pop() {
		if(isEmpty())
			throw new RuntimeException("stack is empty");
		int val = head.value;
		head = head.link;
		return val;
	}
}
