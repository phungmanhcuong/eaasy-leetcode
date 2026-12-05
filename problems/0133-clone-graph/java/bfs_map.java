class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        Map<Node, Node> copyOf = new HashMap<>();
        copyOf.put(node, new Node(node.val));
        Deque<Node> queue = new ArrayDeque<>();
        queue.add(node);
        while (!queue.isEmpty()) {
            Node cur = queue.poll();
            for (Node nb : cur.neighbors) {
                if (!copyOf.containsKey(nb)) { // first time this node is reached: create its clone
                    copyOf.put(nb, new Node(nb.val));
                    queue.add(nb);
                }
                copyOf.get(cur).neighbors.add(copyOf.get(nb)); // every edge is copied when its start is processed
            }
        }
        return copyOf.get(node);
    }
}
