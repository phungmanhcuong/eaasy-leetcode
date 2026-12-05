class Solution {
    public int minimumOperations(TreeNode root) {
        int swaps = 0;
        List<TreeNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) {
            int n = level.size();
            int[] vals = new int[n];
            for (int i = 0; i < n; i++) {
                vals[i] = level.get(i).val;
            }
            int[] sorted = vals.clone();
            Arrays.sort(sorted);
            Map<Integer, Integer> target = new HashMap<>(); // value -> its place in sorted order
            for (int i = 0; i < n; i++) {
                target.put(sorted[i], i);
            }
            boolean[] seen = new boolean[n];
            for (int i = 0; i < n; i++) {
                int len = 0;
                for (int j = i; !seen[j]; j = target.get(vals[j])) { // follow the cycle
                    seen[j] = true;
                    len++;
                }
                if (len > 0) {
                    swaps += len - 1; // a cycle of length c needs c - 1 swaps
                }
            }
            List<TreeNode> next = new ArrayList<>();
            for (TreeNode v : level) {
                if (v.left != null) {
                    next.add(v.left);
                }
                if (v.right != null) {
                    next.add(v.right);
                }
            }
            level = next;
        }
        return swaps;
    }
}
