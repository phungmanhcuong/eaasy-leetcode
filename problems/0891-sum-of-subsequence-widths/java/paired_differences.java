class Solution {
    public int sumSubseqWidths(int[] nums) {
        final long mod = 1_000_000_007;
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        long total = 0;
        long pow = 1; // 2^i
        for (int i = 0; i < n; i++) {
            // the coefficient 2^i multiplies a[i] with a plus sign and a[n-1-i] with a minus sign
            total = (total + (a[i] - a[n - 1 - i]) % mod * pow) % mod;
            pow = pow * 2 % mod;
        }
        return (int) ((total + mod) % mod);
    }
}
