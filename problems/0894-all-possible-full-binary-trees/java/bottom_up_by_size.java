class Solution {
    public List<TreeNode> allPossibleFBT(int n) {
        if (n % 2 == 0) {
            return new ArrayList<>();
        }
        List<List<TreeNode>> trees = new ArrayList<>(); // trees.get(s): all full binary trees with s nodes
        for (int s = 0; s <= n; s++) {
            trees.add(new ArrayList<>());
        }
        trees.get(1).add(new TreeNode(0));
        for (int size = 3; size <= n; size += 2) {
            for (int left = 1; left < size; left += 2) {
                for (TreeNode l : trees.get(left)) {
                    for (TreeNode r : trees.get(size - 1 - left)) {
                        trees.get(size).add(new TreeNode(0, l, r));
                    }
                }
            }
        }
        return trees.get(n);
    }
}
