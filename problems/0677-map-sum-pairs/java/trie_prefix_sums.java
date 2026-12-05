class MapSum {
    private static class Node {
        final Node[] next = new Node[26];
        int sum; // total of the values of all keys that pass through this node
    }

    private final Node root = new Node();
    private final Map<String, Integer> values = new HashMap<>();

    public MapSum() {
    }

    public void insert(String key, int val) {
        int delta = val - values.getOrDefault(key, 0); // an overwrite changes the sums by the difference
        values.put(key, val);
        Node node = root;
        for (char c : key.toCharArray()) {
            if (node.next[c - 'a'] == null) {
                node.next[c - 'a'] = new Node();
            }
            node = node.next[c - 'a'];
            node.sum += delta;
        }
    }

    public int sum(String prefix) {
        Node node = root;
        for (char c : prefix.toCharArray()) {
            node = node.next[c - 'a'];
            if (node == null) {
                return 0; // no key starts with this prefix
            }
        }
        return node.sum;
    }
}
