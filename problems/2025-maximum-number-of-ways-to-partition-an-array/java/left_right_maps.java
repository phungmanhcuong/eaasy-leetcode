class Solution {
    public int waysToPartition(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        long total = prefix[n - 1];
        Map<Long, Integer> left = new HashMap<>(); // splits at or before the changed index
        Map<Long, Integer> right = new HashMap<>(); // splits after it
        for (int p = 0; p < n - 1; p++) { // split after index p: left part nums[0..p]
            right.merge(2 * prefix[p] - total, 1, Integer::sum);
        }
        int best = right.getOrDefault(0L, 0); // no change at all
        for (int i = 0; i < n; i++) { // change nums[i] to k
            long d = k - nums[i];
            // a split before i keeps its prefix, the total grows by d: needs 2 * prefix - total == d;
            // a split at or after i gains d on its prefix as well: needs 2 * prefix - total == -d
            best = Math.max(best, left.getOrDefault(d, 0) + right.getOrDefault(-d, 0));
            if (i < n - 1) { // the split after index i now lies before the next changed index
                long key = 2 * prefix[i] - total;
                right.merge(key, -1, Integer::sum);
                left.merge(key, 1, Integer::sum);
            }
        }
        return best;
    }
}
