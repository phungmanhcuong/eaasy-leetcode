class Solution {
    private final List<Integer> modes = new ArrayList<>();
    private Integer prev = null; // the previous value in sorted order
    private int streak = 0; // how often the current value has been seen in a row
    private int best = 0; // the longest streak so far

    public int[] findMode(TreeNode root) {
        inorder(root);
        int[] res = new int[modes.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = modes.get(i);
        }
        return res;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        streak = prev != null && prev == node.val ? streak + 1 : 1;
        if (streak > best) {
            best = streak;
            modes.clear(); // a strictly longer streak: the earlier modes are beaten
            modes.add(node.val);
        } else if (streak == best) {
            modes.add(node.val);
        }
        prev = node.val;
        inorder(node.right);
    }
}
