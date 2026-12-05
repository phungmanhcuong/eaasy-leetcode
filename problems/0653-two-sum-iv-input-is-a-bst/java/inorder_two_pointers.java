class Solution {
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> values = new ArrayList<>();
        inorder(root, values); // a BST read in order is sorted
        int lo = 0;
        int hi = values.size() - 1;
        while (lo < hi) {
            int sum = values.get(lo) + values.get(hi);
            if (sum == k) {
                return true;
            }
            if (sum < k) {
                lo++;
            } else {
                hi--;
            }
        }
        return false;
    }

    private void inorder(TreeNode node, List<Integer> out) {
        if (node != null) {
            inorder(node.left, out);
            out.add(node.val);
            inorder(node.right, out);
        }
    }
}
