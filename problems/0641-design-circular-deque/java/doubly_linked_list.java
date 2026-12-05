class MyCircularDeque {
    private static class Node {
        final int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private final int capacity;
    private int size = 0;
    private final Node head = new Node(0); // sentinel before the front
    private final Node tail = new Node(0); // sentinel after the rear

    public MyCircularDeque(int k) {
        capacity = k;
        head.next = tail;
        tail.prev = head;
    }

    private void insertAfter(Node at, int value) {
        Node node = new Node(value);
        node.prev = at;
        node.next = at.next;
        at.next.prev = node;
        at.next = node;
        size++;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
    }

    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }
        insertAfter(head, value);
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }
        insertAfter(tail.prev, value);
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }
        remove(head.next);
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }
        remove(tail.prev);
        return true;
    }

    public int getFront() {
        return isEmpty() ? -1 : head.next.val;
    }

    public int getRear() {
        return isEmpty() ? -1 : tail.prev.val;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}
