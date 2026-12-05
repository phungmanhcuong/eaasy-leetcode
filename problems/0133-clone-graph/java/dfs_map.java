class Solution {
    private final Map<Node, Node> copyOf = new HashMap<>(); // original -> clone; also the "visited" record

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        Node copy = copyOf.get(node);
        if (copy != null) {
            return copy; // already cloned (or being cloned): reuse it, do not recurse again
        }
        copy = new Node(node.val);
        copyOf.put(node, copy); // register BEFORE visiting the neighbours, or a cycle recurses for ever
        for (Node nb : node.neighbors) {
            copy.neighbors.add(cloneGraph(nb));
        }
        return copy;
    }
}
