class Adapter {
    /** args: [values, pos]. Returns the index of the node the solution returns, or -1 for null. */
    static Object run(List<Object> args) {
        List<?> values = (List<?>) args.get(0);
        int pos = (Integer) args.get(1);
        List<ListNode> nodes = new ArrayList<>();
        for (Object v : values) {
            ListNode node = new ListNode((Integer) v);
            if (!nodes.isEmpty()) {
                nodes.get(nodes.size() - 1).next = node;
            }
            nodes.add(node);
        }
        if (pos >= 0 && !nodes.isEmpty()) {
            nodes.get(nodes.size() - 1).next = nodes.get(pos);
        }
        ListNode res = new Solution().detectCycle(nodes.isEmpty() ? null : nodes.get(0));
        for (int i = 0; i < nodes.size(); i++) {
            if (nodes.get(i) == res) {
                return i;
            }
        }
        return res == null ? -1 : -2; // -2: a node that is not part of the list
    }
}
