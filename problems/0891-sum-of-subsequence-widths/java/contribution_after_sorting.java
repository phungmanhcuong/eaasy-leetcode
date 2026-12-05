class Solution {
    public int sumSubseqWidths(int[] nums) {
        final long mod = 1_000_000_007;
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        long[] pow = new long[n]; // pow[i] = 2^i modulo the prime
        pow[0] = 1;
        for (int i = 1; i < n; i++) {
            pow[i] = pow[i - 1] * 2 % mod;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            // maximum of the 2^i subsequences built from smaller-or-equal positions,
            // minimum of the 2^(n-1-i) subsequences built from later positions
            total = (total + a[i] * ((pow[i] - pow[n - 1 - i] + mod) % mod)) % mod;
        }
        return (int) total;
    }
}
