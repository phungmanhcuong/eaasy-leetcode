class Solution {
    public int evenSumSubgraphs(int[] nums, int[][] edges) {
        int n = nums.length;
        int[] adj = new int[n]; // neighbours of each node as a bitmask
        for (int[] e : edges) {
            adj[e[0]] |= 1 << e[1];
            adj[e[1]] |= 1 << e[0];
        }
        int count = 0;
        for (int s = 1; s < 1 << n; s++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if ((s >> i & 1) == 1) {
                    sum += nums[i];
                }
            }
            if (sum % 2 != 0) {
                continue;
            }
            int seen = s & -s; // start from the lowest node in s
            int frontier = seen;
            while (frontier != 0) {
                int next = 0;
                for (int i = 0; i < n; i++) {
                    if ((frontier >> i & 1) == 1) {
                        next |= adj[i];
                    }
                }
                next &= s & ~seen; // only nodes inside s, not seen yet
                seen |= next;
                frontier = next;
            }
            if (seen == s) {
                count++; // connected and even
            }
        }
        return count;
    }
}
