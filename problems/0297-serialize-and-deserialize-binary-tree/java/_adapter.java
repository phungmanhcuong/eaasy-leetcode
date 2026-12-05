class Adapter {
    /** args: [tree in level order]. Serialises with one Codec, deserialises with another, returns the result in level order. */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        TreeNode root = null;
        if (!vals.isEmpty() && vals.get(0) != null) {
            root = new TreeNode((Integer) vals.get(0));
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.add(root);
            int i = 1;
            while (!queue.isEmpty() && i < vals.size()) {
                TreeNode node = queue.poll();
                if (vals.get(i) != null) {
                    node.left = new TreeNode((Integer) vals.get(i));
                    queue.add(node.left);
                }
                i++;
                if (i < vals.size() && vals.get(i) != null) {
                    node.right = new TreeNode((Integer) vals.get(i));
                    queue.add(node.right);
                }
                i++;
            }
        }
        String data = new Codec().serialize(root);
        if (data == null) {
            return "serialize returned null";
        }
        TreeNode copy = new Codec().deserialize(data);
        if (root != null && copy == root) {
            return "deserialize returned the original object";
        }
        List<Object> out = new ArrayList<>();
        Deque<TreeNode> queue = new LinkedList<>(); // LinkedList: null entries are needed
        queue.add(copy);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                out.add(null);
            } else {
                out.add(node.val);
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        while (!out.isEmpty() && out.get(out.size() - 1) == null) {
            out.remove(out.size() - 1); // LeetCode's level-order form has no trailing nulls
        }
        return out;
    }
}
