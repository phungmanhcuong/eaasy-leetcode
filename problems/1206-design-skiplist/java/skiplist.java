class Skiplist {
    private static final int MAX_LEVEL = 16;

    private static class Node {
        final int val;
        final Node[] next;

        Node(int val, int height) {
            this.val = val;
            this.next = new Node[height];
        }
    }

    private final Node head = new Node(-1, MAX_LEVEL); // sentinel present on every level
    private final Random random = new Random();

    public Skiplist() {
    }

    /** For every level the last node whose value is smaller than target. */
    private Node[] predecessors(int target) {
        Node[] prev = new Node[MAX_LEVEL];
        Node node = head;
        for (int level = MAX_LEVEL - 1; level >= 0; level--) {
            while (node.next[level] != null && node.next[level].val < target) {
                node = node.next[level]; // run along the level
            }
            prev[level] = node; // then drop one level down
        }
        return prev;
    }

    public boolean search(int target) {
        Node candidate = predecessors(target)[0].next[0];
        return candidate != null && candidate.val == target;
    }

    public void add(int num) {
        Node[] prev = predecessors(num);
        int height = 1;
        while (height < MAX_LEVEL && random.nextBoolean()) {
            height++; // each extra level with probability 1/2
        }
        Node node = new Node(num, height);
        for (int level = 0; level < height; level++) {
            node.next[level] = prev[level].next[level];
            prev[level].next[level] = node;
        }
    }

    public boolean erase(int num) {
        Node[] prev = predecessors(num);
        Node node = prev[0].next[0];
        if (node == null || node.val != num) {
            return false;
        }
        for (int level = 0; level < node.next.length; level++) {
            if (prev[level].next[level] == node) {
                prev[level].next[level] = node.next[level]; // unlink this one node on each of its levels
            }
        }
        return true;
    }
}
