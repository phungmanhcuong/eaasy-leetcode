class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        walk(root, 0, res);
        return res;
    }

    private void walk(TreeNode node, int depth, List<List<Integer>> res) {
        if (node == null) {
            return;
        }
        if (depth == res.size()) {
            res.add(new LinkedList<>()); // a linked list: adding at the front is O(1)
        }
        if (depth % 2 == 0) {
            res.get(depth).add(node.val);
        } else {
            res.get(depth).add(0, node.val); // odd levels are read right to left
        }
        walk(node.left, depth + 1, res);
        walk(node.right, depth + 1, res);
    }
}
