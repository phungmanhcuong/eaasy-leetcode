class Adapter {
    /**
     * args: [level-order values with nulls]. Builds the tree, calls connect, and returns one list per level,
     * read by following the next pointers from the leftmost node of that level.
     */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        Node root = null;
        if (!vals.isEmpty() && vals.get(0) != null) {
            root = new Node((Integer) vals.get(0));
            Deque<Node> queue = new ArrayDeque<>();
            queue.add(root);
            int i = 1;
            while (!queue.isEmpty() && i < vals.size()) {
                Node node = queue.poll();
                if (vals.get(i) != null) {
                    node.left = new Node((Integer) vals.get(i));
                    queue.add(node.left);
                }
                i++;
                if (i < vals.size() && vals.get(i) != null) {
                    node.right = new Node((Integer) vals.get(i));
                    queue.add(node.right);
                }
                i++;
            }
        }
        Node res = new Solution().connect(root);
        List<Object> levels = new ArrayList<>();
        Node start = res;
        while (start != null) {
            List<Object> level = new ArrayList<>();
            Node nextStart = null;
            for (Node node = start; node != null; node = node.next) {
                level.add(node.val);
                if (nextStart == null) {
                    nextStart = node.left != null ? node.left : node.right;
                }
            }
            levels.add(level);
            start = nextStart;
        }
        return levels;
    }
}
