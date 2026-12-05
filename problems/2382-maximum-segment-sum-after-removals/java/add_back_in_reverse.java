class Solution {
    private int[] parent;
    private long[] sum; // segment sum, stored at the root

    public long[] maximumSegmentSum(int[] nums, int[] removeQueries) {
        int n = nums.length;
        parent = new int[n];
        sum = new long[n];
        boolean[] present = new boolean[n];
        long[] res = new long[n];
        long best = 0;
        for (int q = n - 1; q >= 0; q--) { // undo the removals from the last one
            res[q] = best; // the answer after removal q = the state before adding it back
            int i = removeQueries[q];
            present[i] = true;
            parent[i] = i;
            sum[i] = nums[i];
            if (i > 0 && present[i - 1]) {
                union(i, i - 1);
            }
            if (i + 1 < n && present[i + 1]) {
                union(i, i + 1);
            }
            best = Math.max(best, sum[find(i)]);
        }
        return res;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        parent[ra] = rb;
        sum[rb] += sum[ra];
    }
}
