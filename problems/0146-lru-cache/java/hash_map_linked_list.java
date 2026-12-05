class LRUCache {
    private static final class Node {
        int key;
        int value;
        Node prev;
        Node next;
    }

    private final int capacity;
    private final Map<Integer, Node> byKey = new HashMap<>();
    // head <-> most recent <-> ... <-> least recent <-> tail; head and tail are placeholders
    private final Node head = new Node();
    private final Node tail = new Node();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = byKey.get(key);
        if (node == null) {
            return -1;
        }
        unlink(node);
        addFirst(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = byKey.get(key);
        if (node != null) {
            node.value = value;
            unlink(node);
            addFirst(node);
            return;
        }
        if (byKey.size() == capacity) {
            Node oldest = tail.prev;
            unlink(oldest);
            byKey.remove(oldest.key); // the node stores its key for this line
        }
        node = new Node();
        node.key = key;
        node.value = value;
        byKey.put(key, node);
        addFirst(node);
    }

    private void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addFirst(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
