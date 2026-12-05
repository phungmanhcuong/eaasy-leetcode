class Solution {
    public long weightedSum(int[] parent, int[] nums) {
        int n = parent.length;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parent[i]).add(i); // a parent can have a larger label than its child
        }
        int[] depth = new int[n];
        int[] order = new int[n];
        int len = 0;
        order[len++] = 0;
        depth[0] = 1;
        int height = 1;
        for (int i = 0; i < len; i++) {
            for (int c : children.get(order[i])) {
                depth[c] = depth[order[i]] + 1;
                height = Math.max(height, depth[c]);
                order[len++] = c;
            }
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) nums[i] * (height - depth[i] + 1);
        }
        return total;
    }
}
