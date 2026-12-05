class Solution {
    private final Map<String, Integer> idOf = new HashMap<>(); // (value, left id, right id) -> id of that shape
    private final Map<Integer, Integer> count = new HashMap<>();
    private final List<TreeNode> res = new ArrayList<>();

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        id(root);
        return res;
    }

    /** A small integer that is equal for two subtrees exactly when they are identical; 0 for null. */
    private int id(TreeNode node) {
        if (node == null) {
            return 0;
        }
        String triple = node.val + "," + id(node.left) + "," + id(node.right); // constant size
        Integer known = idOf.get(triple);
        int me = known != null ? known : idOf.size() + 1;
        idOf.put(triple, me);
        if (count.merge(me, 1, Integer::sum) == 2) {
            res.add(node);
        }
        return me;
    }
}
