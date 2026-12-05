class Solution {
    private final List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> levelOrder(Node root) {
        visit(root, 0);
        return res;
    }

    private void visit(Node node, int depth) {
        if (node == null) {
            return;
        }
        if (depth == res.size()) {
            res.add(new ArrayList<>()); // the first node seen at this depth opens its list
        }
        res.get(depth).add(node.val);
        for (Node child : node.children) {
            visit(child, depth + 1);
        }
    }
}
