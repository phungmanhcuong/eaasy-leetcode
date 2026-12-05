class Adapter {
    /** args: [N-ary tree in LeetCode's level-order form: the children of each node end with null]. */
    static Object run(List<Object> args) {
        return new Solution().levelOrder(build((List<?>) args.get(0)));
    }

    static Node build(List<?> vals) {
        if (vals.isEmpty() || vals.get(0) == null) {
            return null;
        }
        Node root = new Node(((Number) vals.get(0)).intValue());
        Deque<Node> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 2; // vals[1] is the null that closes the root's own group
        while (!queue.isEmpty() && i < vals.size()) {
            Node parent = queue.poll();
            while (i < vals.size() && vals.get(i) != null) {
                Node child = new Node(((Number) vals.get(i)).intValue());
                parent.children.add(child);
                queue.add(child);
                i++;
            }
            i++; // the null that ends this parent's children
        }
        return root;
    }
}
