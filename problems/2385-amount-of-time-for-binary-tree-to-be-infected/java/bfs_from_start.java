class Solution {
    public int amountOfTime(TreeNode root, int start) {
        Map<Integer, List<Integer>> adj = new HashMap<>(); // values are unique, so use them as node ids
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode v = stack.pop();
            adj.computeIfAbsent(v.val, k -> new ArrayList<>());
            for (TreeNode c : new TreeNode[] {v.left, v.right}) {
                if (c != null) {
                    adj.get(v.val).add(c.val);
                    adj.computeIfAbsent(c.val, k -> new ArrayList<>()).add(v.val); // infection goes up too
                    stack.push(c);
                }
            }
        }
        Set<Integer> seen = new HashSet<>();
        seen.add(start);
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        int minutes = -1;
        while (!queue.isEmpty()) { // one BFS level per minute
            minutes++;
            for (int size = queue.size(); size > 0; size--) {
                for (int u : adj.get(queue.poll())) {
                    if (seen.add(u)) {
                        queue.add(u);
                    }
                }
            }
        }
        return minutes;
    }
}
