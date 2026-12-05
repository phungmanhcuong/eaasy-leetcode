class Solution {
    private final Map<String, Integer> seen = new HashMap<>(); // serialisation -> how many subtrees have it
    private final List<TreeNode> res = new ArrayList<>();

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        serialize(root);
        return res;
    }

    private String serialize(TreeNode node) {
        if (node == null) {
            return "#";
        }
        // value first, with separators: the string determines the subtree uniquely
        String key = node.val + "," + serialize(node.left) + "," + serialize(node.right);
        if (seen.merge(key, 1, Integer::sum) == 2) {
            res.add(node); // report each duplicated shape once: when its second copy is met
        }
        return key;
    }
}
