class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> rests = new ArrayDeque<>();
        Deque<List<Integer>> paths = new ArrayDeque<>(); // each stack entry owns its own path
        nodes.push(root);
        rests.push(targetSum - root.val);
        paths.push(new ArrayList<>(List.of(root.val)));
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int rest = rests.pop();
            List<Integer> path = paths.pop();
            if (node.left == null && node.right == null && rest == 0) {
                res.add(path);
            }
            for (TreeNode child : new TreeNode[] {node.left, node.right}) {
                if (child != null) {
                    List<Integer> next = new ArrayList<>(path);
                    next.add(child.val);
                    nodes.push(child);
                    rests.push(rest - child.val);
                    paths.push(next);
                }
            }
        }
        return res;
    }
}
