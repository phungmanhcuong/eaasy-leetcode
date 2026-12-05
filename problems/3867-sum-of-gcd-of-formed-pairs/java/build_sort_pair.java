class Solution {
    public long gcdSum(int[] nums) {
        int n = nums.length;
        long[] g = new long[n];
        long mx = 0;
        for (int i = 0; i < n; i++) {
            mx = Math.max(mx, nums[i]); // running maximum
            g[i] = gcd(nums[i], mx);
        }
        Arrays.sort(g);
        long total = 0;
        for (int i = 0, j = n - 1; i < j; i++, j--) { // smallest with largest
            total += gcd(g[i], g[j]);
        }
        return total;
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
