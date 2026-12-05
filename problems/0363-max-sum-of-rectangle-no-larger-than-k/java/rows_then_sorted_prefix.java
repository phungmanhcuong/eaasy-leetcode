class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int best = Integer.MIN_VALUE;
        for (int top = 0; top < m; top++) {
            int[] col = new int[n]; // col[c]: sum of column c between rows top and bottom
            for (int bottom = top; bottom < m; bottom++) {
                for (int c = 0; c < n; c++) {
                    col[c] += matrix[bottom][c];
                }
                best = Math.max(best, bestAtMost(col, k));
                if (best == k) {
                    return k; // cannot do better
                }
            }
        }
        return best;
    }

    /** Largest subarray sum that does not exceed k. */
    private int bestAtMost(int[] nums, int k) {
        TreeSet<Integer> prefixes = new TreeSet<>(); // prefix sums seen so far
        prefixes.add(0);
        int best = Integer.MIN_VALUE;
        int prefix = 0;
        for (int x : nums) {
            prefix += x;
            // want an earlier prefix p with prefix - p <= k, that is p >= prefix - k, and p as small as possible
            Integer p = prefixes.ceiling(prefix - k);
            if (p != null) {
                best = Math.max(best, prefix - p);
            }
            prefixes.add(prefix);
        }
        return best;
    }
}
