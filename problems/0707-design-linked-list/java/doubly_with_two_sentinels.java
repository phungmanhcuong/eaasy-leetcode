class MyLinkedList {
    private static class Node {
        int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private final Node head = new Node(0); // sentinel before the first element
    private final Node tail = new Node(0); // sentinel after the last element
    private int size = 0;

    public MyLinkedList() {
        head.next = tail;
        tail.prev = head;
    }

    /** The node at position index; index == size gives the tail sentinel. Walks from the nearer end. */
    private Node at(int index) {
        Node node;
        if (index <= size / 2) {
            node = head.next;
            for (int i = 0; i < index; i++) {
                node = node.next;
            }
        } else {
            node = tail;
            for (int i = size; i > index; i--) {
                node = node.prev;
            }
        }
        return node;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }
        return at(index).val;
    }

    public void addAtHead(int val) {
        addAtIndex(0, val);
    }

    public void addAtTail(int val) {
        addAtIndex(size, val);
    }

    public void addAtIndex(int index, int val) {
        if (index < 0 || index > size) {
            return;
        }
        Node next = at(index); // the new node goes in front of it
        Node node = new Node(val);
        node.prev = next.prev;
        node.next = next;
        next.prev.next = node;
        next.prev = node;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            return;
        }
        Node node = at(index);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
    }
}
