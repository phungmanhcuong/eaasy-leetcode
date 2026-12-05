class Adapter {
    /**
     * args: [adjacency list]: entry i lists the neighbours of the node with value i + 1.
     * Clones the graph from node 1 and returns the clone's adjacency list in the same form,
     * or an error text when the clone shares a node with the original.
     */
    static Object run(List<Object> args) {
        List<?> adj = (List<?>) args.get(0);
        int n = adj.size();
        Node[] nodes = new Node[n + 1];
        for (int i = 1; i <= n; i++) {
            nodes[i] = new Node(i);
        }
        for (int i = 1; i <= n; i++) {
            for (Object v : (List<?>) adj.get(i - 1)) {
                nodes[i].neighbors.add(nodes[(Integer) v]);
            }
        }
        Node clone = new Solution().cloneGraph(n == 0 ? null : nodes[1]);
        if (clone == null) {
            return new ArrayList<>();
        }
        Set<Node> originals = Collections.newSetFromMap(new IdentityHashMap<>());
        for (int i = 1; i <= n; i++) {
            originals.add(nodes[i]);
        }
        Map<Integer, Node> byVal = new TreeMap<>();
        Deque<Node> queue = new ArrayDeque<>();
        queue.add(clone);
        byVal.put(clone.val, clone);
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            if (originals.contains(node)) {
                return "the clone contains a node of the original graph";
            }
            for (Node nb : node.neighbors) {
                Node known = byVal.get(nb.val);
                if (known == null) {
                    byVal.put(nb.val, nb);
                    queue.add(nb);
                } else if (known != nb) {
                    return "two different clone nodes carry the value " + nb.val;
                }
            }
        }
        List<Object> out = new ArrayList<>();
        for (Node node : byVal.values()) {
            List<Object> row = new ArrayList<>();
            for (Node nb : node.neighbors) {
                row.add(nb.val);
            }
            out.add(row);
        }
        return out;
    }
}
