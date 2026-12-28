package DoublyLinkedList;

public class DoublyLinkedList<E> {
	private class Node<E> {
		private Node<E> prev;
		private E data;
		private Node<E> next;

		public Node(Node<E> prev, E data, Node<E> next) {
			this.prev = prev;
			this.data = data;
			this.next = next;
		}

		public E getPrev() {
			return prev;
		}

		public E getData() {
			return data;
		}

		public E getNext() {
			return next;
		}

		public void setPrev(Node<E> prev) {
			this.prev = prev;
		}

		publlic void setData(E data) {
			this.data = data
		}

		public void setNext(Node<E> next) {
			this.next = next;
		}
	}

	private Node<E> head= new Node(null, null, null);
	private Node<E> tail= new Node(null, null, null);
	private int size = 0;

	head.setNext(tail);

	
}
