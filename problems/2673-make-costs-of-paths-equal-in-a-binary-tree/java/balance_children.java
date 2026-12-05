class Solution {
    public int minIncrements(int n, int[] cost) {
        int[] path = cost.clone(); // path[i]: cost from node i + 1 down to its leaves (after fixing)
        int added = 0;
        for (int v = n / 2; v >= 1; v--) { // inner nodes, from the bottom up (1-based)
            int left = path[2 * v - 1];
            int right = path[2 * v];
            added += Math.abs(left - right); // raise the cheaper side to match
            path[v - 1] += Math.max(left, right);
        }
        return added;
    }
}
