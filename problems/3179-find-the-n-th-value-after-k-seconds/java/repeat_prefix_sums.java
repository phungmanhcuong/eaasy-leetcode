class Solution {
    public int valueAfterKSeconds(int n, int k) {
        final long mod = 1_000_000_007;
        long[] a = new long[n];
        Arrays.fill(a, 1);
        for (int s = 0; s < k; s++) {
            for (int i = 1; i < n; i++) {
                a[i] = (a[i] + a[i - 1]) % mod; // every value becomes the sum of everything up to it
            }
        }
        return (int) a[n - 1];
    }
}
