class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> nodes = new ArrayList<>(); // {column, row, value}
        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<int[]> position = new ArrayDeque<>();
        stack.push(root);
        position.push(new int[] {0, 0});
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            int[] p = position.pop();
            nodes.add(new int[] {p[0], p[1], node.val});
            if (node.left != null) {
                stack.push(node.left);
                position.push(new int[] {p[0] - 1, p[1] + 1});
            }
            if (node.right != null) {
                stack.push(node.right);
                position.push(new int[] {p[0] + 1, p[1] + 1});
            }
        }
        nodes.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0])
            : a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[2], b[2]));
        List<List<Integer>> res = new ArrayList<>();
        int previousColumn = Integer.MIN_VALUE;
        for (int[] node : nodes) {
            if (node[0] != previousColumn) {
                res.add(new ArrayList<>()); // a new column starts
                previousColumn = node[0];
            }
            res.get(res.size() - 1).add(node[2]);
        }
        return res;
    }
}
