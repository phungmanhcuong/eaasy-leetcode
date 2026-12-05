class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) { // give every node a way up
            TreeNode node = stack.pop();
            if (node.left != null) {
                parent.put(node.left, node);
                stack.push(node.left);
            }
            if (node.right != null) {
                parent.put(node.right, node);
                stack.push(node.right);
            }
        }
        Set<TreeNode> seen = new HashSet<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(target);
        seen.add(target);
        for (int dist = 0; dist < k && !queue.isEmpty(); dist++) { // k rounds of an ordinary BFS
            for (int i = queue.size(); i > 0; i--) {
                TreeNode node = queue.poll();
                for (TreeNode next : new TreeNode[] {node.left, node.right, parent.get(node)}) {
                    if (next != null && seen.add(next)) {
                        queue.add(next);
                    }
                }
            }
        }
        List<Integer> res = new ArrayList<>();
        for (TreeNode node : queue) {
            res.add(node.val);
        }
        return res;
    }
}
