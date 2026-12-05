class Solution {
    private final List<Integer> sorted = new ArrayList<>();

    public TreeNode balanceBST(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (node != null || !stack.isEmpty()) { // inorder: the values come out sorted
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            sorted.add(node.val);
            node = node.right;
        }
        return build(0, sorted.size() - 1);
    }

    private TreeNode build(int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        int mid = (lo + hi) / 2; // the middle value: half the values on each side
        TreeNode node = new TreeNode(sorted.get(mid));
        node.left = build(lo, mid - 1);
        node.right = build(mid + 1, hi);
        return node;
    }
}
