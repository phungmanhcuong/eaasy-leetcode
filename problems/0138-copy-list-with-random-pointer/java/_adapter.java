class Adapter {
    /**
     * args: [[[val, randomIndex or null], ...]]. Builds the list, copies it, and returns the copy in the same
     * form. Returns an error text when the copy shares a node with the original or the original was changed.
     */
    static Object run(List<Object> args) {
        List<?> spec = (List<?>) args.get(0);
        List<Node> nodes = new ArrayList<>();
        for (Object o : spec) {
            nodes.add(new Node((Integer) ((List<?>) o).get(0)));
        }
        for (int i = 0; i < nodes.size(); i++) {
            nodes.get(i).next = i + 1 < nodes.size() ? nodes.get(i + 1) : null;
            Object r = ((List<?>) spec.get(i)).get(1);
            nodes.get(i).random = r == null ? null : nodes.get((Integer) r);
        }
        Node copy = new Solution().copyRandomList(nodes.isEmpty() ? null : nodes.get(0));
        // the original must be intact
        for (int i = 0; i < nodes.size(); i++) {
            Object r = ((List<?>) spec.get(i)).get(1);
            if (nodes.get(i).next != (i + 1 < nodes.size() ? nodes.get(i + 1) : null)
                    || nodes.get(i).random != (r == null ? null : nodes.get((Integer) r))) {
                return "the original list was changed";
            }
        }
        Set<Node> originals = Collections.newSetFromMap(new IdentityHashMap<>());
        originals.addAll(nodes);
        Map<Node, Integer> index = new IdentityHashMap<>();
        List<Node> copies = new ArrayList<>();
        for (Node node = copy; node != null; node = node.next) {
            if (originals.contains(node)) {
                return "the copy contains a node of the original list";
            }
            index.put(node, copies.size());
            copies.add(node);
        }
        List<Object> out = new ArrayList<>();
        for (Node node : copies) {
            if (node.random != null && !index.containsKey(node.random)) {
                return "a random pointer of the copy leaves the copy";
            }
            List<Object> pair = new ArrayList<>();
            pair.add(node.val);
            pair.add(node.random == null ? null : index.get(node.random));
            out.add(pair);
        }
        return out;
    }
}
