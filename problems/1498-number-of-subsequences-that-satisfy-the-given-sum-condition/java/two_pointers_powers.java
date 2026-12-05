class Solution {
    public int numSubseq(int[] nums, int target) {
        final int mod = 1_000_000_007;
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int[] pow2 = new int[n]; // pow2[i] = 2^i mod 10^9 + 7
        pow2[0] = 1;
        for (int i = 1; i < n; i++) {
            pow2[i] = pow2[i - 1] * 2 % mod;
        }
        int lo = 0;
        int hi = n - 1;
        long count = 0;
        while (lo <= hi) {
            if (a[lo] + a[hi] > target) {
                hi--; // a[hi] is too big even with the smallest value
            } else {
                // a[lo] is the minimum; each of a[lo+1..hi] may be in or out
                count += pow2[hi - lo];
                lo++;
            }
        }
        return (int) (count % mod);
    }
}
