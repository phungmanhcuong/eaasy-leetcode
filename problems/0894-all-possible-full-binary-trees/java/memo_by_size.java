class Solution {
    private final Map<Integer, List<TreeNode>> memo = new HashMap<>();

    public List<TreeNode> allPossibleFBT(int n) {
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        List<TreeNode> res = new ArrayList<>();
        if (n == 1) {
            res.add(new TreeNode(0));
        } else if (n % 2 == 1) { // a full binary tree has an odd number of nodes
            for (int left = 1; left < n; left += 2) { // nodes in the left subtree
                for (TreeNode l : allPossibleFBT(left)) {
                    for (TreeNode r : allPossibleFBT(n - 1 - left)) {
                        res.add(new TreeNode(0, l, r)); // subtrees are shared between results, never modified
                    }
                }
            }
        }
        memo.put(n, res);
        return res;
    }
}
