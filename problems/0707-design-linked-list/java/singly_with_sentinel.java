class MyLinkedList {
    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private final Node head = new Node(0); // sentinel: the real first node is head.next
    private int size = 0;

    public MyLinkedList() {
    }

    /** The node just before position index (the sentinel for index 0). */
    private Node before(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }
        return before(index).next.val;
    }

    public void addAtHead(int val) {
        addAtIndex(0, val);
    }

    public void addAtTail(int val) {
        addAtIndex(size, val);
    }

    public void addAtIndex(int index, int val) {
        if (index < 0 || index > size) {
            return; // index == size is allowed: append
        }
        Node prev = before(index);
        Node node = new Node(val);
        node.next = prev.next;
        prev.next = node;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            return;
        }
        Node prev = before(index);
        prev.next = prev.next.next;
        size--;
    }
}
