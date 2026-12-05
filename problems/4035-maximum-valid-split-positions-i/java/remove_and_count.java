class Solution {
    public int maxValidSplits(int[] nums) {
        int n = nums.length;
        int best = score(nums, -1); // remove nothing
        for (int skip = 0; skip < n; skip++) {
            best = Math.max(best, score(nums, skip));
        }
        return best;
    }

    private int score(int[] nums, int skip) {
        int m = 0;
        int[] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (i != skip) {
                arr[m++] = nums[i];
            }
        }
        if (m < 2) {
            return 0;
        }
        long[] suf = new long[m + 1]; // gcd of arr[i ..]
        for (int i = m - 1; i >= 0; i--) {
            suf[i] = gcd(suf[i + 1], arr[i]);
        }
        long pre = 0;
        int count = 0;
        for (int i = 0; i + 1 < m; i++) {
            pre = gcd(pre, arr[i]);
            if (pre == suf[i + 1]) {
                count++;
            }
        }
        return count;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
