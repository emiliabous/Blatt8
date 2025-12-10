package h2;

public class SimpleList {
	public Node head;

	SimpleList(Node head) {
		this.head = head;
	}

	public Node getFirst() {
		return head;
	}

	public Node getLast() {
		Node n = head;
		while (n.next != null) {
			n = n.next;
		}
		return n;
	}

	public void append(int newValue) {
		Node v = new Node(newValue);
		getLast().next = v;
	}

	public Node findFirst(int value) {
		Node j = head;
		while (j != null) {
			if (j.value == value) {
				return j;
			}
			j = j.next;
		}
		return null;
	}

	public boolean insertAfter(int preValue, int newValue) {
		Node k = findFirst(preValue);
		if (k == null)
			return false;
		Node w = new Node(newValue);
		w.next = k.next;
		k.next = w;
		return true;
	}

	public boolean delete(int value) {
		Node q = findFirst(value);
		if (q == null) {
			return false;
		}
		Node r = head;
		while (r.next != q) {
			r = r.next;
		}
		r.next = q.next;
		return true;
	}
}
