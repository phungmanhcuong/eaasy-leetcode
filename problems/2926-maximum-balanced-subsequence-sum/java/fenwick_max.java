class Solution {
    public long maxBalancedSubsequenceSum(int[] nums) {
        int n = nums.length;
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) {
            keys[i] = (long) nums[i] - i; // the rule: these keys must not go down
        }
        long[] sorted = keys.clone();
        Arrays.sort(sorted);
        long[] tree = new long[n + 1]; // Fenwick tree: best sum ending at a key up to a given rank
        Arrays.fill(tree, Long.MIN_VALUE);
        long best = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int rank = Arrays.binarySearch(sorted, keys[i]);
            while (rank > 0 && sorted[rank - 1] == keys[i]) {
                rank--; // first copy of an equal key
            }
            rank++; // 1-based
            long before = Long.MIN_VALUE;
            for (int r = rank; r > 0; r -= r & -r) {
                before = Math.max(before, tree[r]);
            }
            long here = nums[i] + Math.max(0, before); // a negative earlier sum is not worth keeping
            best = Math.max(best, here);
            for (int r = rank; r <= n; r += r & -r) {
                tree[r] = Math.max(tree[r], here);
            }
        }
        return best;
    }
}
