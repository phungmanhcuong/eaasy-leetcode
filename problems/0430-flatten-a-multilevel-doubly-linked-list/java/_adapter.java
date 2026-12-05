class Adapter {
    /**
     * args: [list]. An element is a value, or [value, child list] for a node that has a child.
     * Returns the values of the flattened list, or an error text if a child pointer is left or a prev pointer is wrong.
     */
    static Object run(List<Object> args) {
        Node head = build((List<?>) args.get(0));
        Node res = new Solution().flatten(head);
        List<Object> out = new ArrayList<>();
        Node prev = null;
        for (Node node = res; node != null; node = node.next) {
            if (node.child != null) {
                return "node " + node.val + " still has a child";
            }
            if (node.prev != prev) {
                return "wrong prev pointer at node " + node.val;
            }
            out.add(node.val);
            prev = node;
            if (out.size() > 100000) {
                return "the list does not end";
            }
        }
        return out;
    }

    static Node build(List<?> items) {
        Node head = null;
        Node tail = null;
        for (Object item : items) {
            Node node;
            if (item instanceof List) {
                List<?> pair = (List<?>) item;
                node = new Node(((Number) pair.get(0)).intValue());
                node.child = build((List<?>) pair.get(1));
            } else {
                node = new Node(((Number) item).intValue());
            }
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
                node.prev = tail;
            }
            tail = node;
        }
        return head;
    }
}
