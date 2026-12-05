class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        TreeNode start = null;
        TreeNode dest = null;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) { // record parents and find both nodes (no recursion: the tree can be deep)
            TreeNode v = stack.pop();
            if (v.val == startValue) {
                start = v;
            }
            if (v.val == destValue) {
                dest = v;
            }
            for (TreeNode c : new TreeNode[] {v.left, v.right}) {
                if (c != null) {
                    parent.put(c, v);
                    stack.push(c);
                }
            }
        }
        String a = pathFromRoot(start, parent);
        String b = pathFromRoot(dest, parent);
        int common = 0;
        while (common < a.length() && common < b.length() && a.charAt(common) == b.charAt(common)) {
            common++; // the shared part leads to the lowest common ancestor
        }
        return "U".repeat(a.length() - common) + b.substring(common);
    }

    private String pathFromRoot(TreeNode node, Map<TreeNode, TreeNode> parent) {
        StringBuilder sb = new StringBuilder();
        for (TreeNode v = node; parent.containsKey(v); v = parent.get(v)) {
            sb.append(parent.get(v).left == v ? 'L' : 'R'); // built from the node upwards
        }
        return sb.reverse().toString();
    }
}
