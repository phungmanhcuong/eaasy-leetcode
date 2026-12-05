class Solution {
    private Map<Integer, TreeNode> byRoot;

    public TreeNode canMerge(List<TreeNode> trees) {
        byRoot = new HashMap<>(); // root value -> tree (all root values are different)
        Set<Integer> leaves = new HashSet<>();
        for (TreeNode t : trees) {
            byRoot.put(t.val, t);
            if (t.left != null) {
                leaves.add(t.left.val);
            }
            if (t.right != null) {
                leaves.add(t.right.val);
            }
        }
        TreeNode root = null;
        for (TreeNode t : trees) {
            if (!leaves.contains(t.val)) { // no leaf refers to it: it must be the top
                if (root != null) {
                    return null; // two possible tops: they can never join
                }
                root = t;
            }
        }
        if (root == null) {
            return null;
        }
        byRoot.remove(root.val);
        if (!glue(root, Long.MIN_VALUE, Long.MAX_VALUE) || !byRoot.isEmpty()) {
            return null; // not a valid BST, or some tree was never used
        }
        return root;
    }

    /** Check node is inside (low, high), replacing leaves by the tree rooted at their value. */
    private boolean glue(TreeNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.val <= low || node.val >= high) {
            return false;
        }
        if (node.left == null && node.right == null) {
            TreeNode next = byRoot.remove(node.val);
            if (next != null) { // use that tree here
                node.left = next.left;
                node.right = next.right;
            }
        }
        return glue(node.left, low, node.val) && glue(node.right, node.val, high);
    }
}
