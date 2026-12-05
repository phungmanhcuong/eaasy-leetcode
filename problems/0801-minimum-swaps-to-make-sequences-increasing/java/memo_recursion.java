class Solution {
    private int[] a;
    private int[] b;
    private Integer[][] memo;

    public int minSwap(int[] nums1, int[] nums2) {
        a = nums1;
        b = nums2;
        memo = new Integer[a.length][2];
        return Math.min(solve(1, 0), 1 + solve(1, 1));
    }

    /** Fewest swaps for positions i.. given whether position i - 1 was swapped. */
    private int solve(int i, int prevSwapped) {
        if (i == a.length) {
            return 0;
        }
        if (memo[i][prevSwapped] != null) {
            return memo[i][prevSwapped];
        }
        int prevA = prevSwapped == 1 ? b[i - 1] : a[i - 1]; // the values that actually precede position i
        int prevB = prevSwapped == 1 ? a[i - 1] : b[i - 1];
        int best = Integer.MAX_VALUE / 2;
        if (prevA < a[i] && prevB < b[i]) {
            best = Math.min(best, solve(i + 1, 0)); // keep position i
        }
        if (prevA < b[i] && prevB < a[i]) {
            best = Math.min(best, 1 + solve(i + 1, 1)); // swap position i
        }
        memo[i][prevSwapped] = best;
        return best;
    }
}
