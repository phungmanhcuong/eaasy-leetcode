class Solution {
    public int minimumPossibleSum(int n, int target) {
        final long mod = 1_000_000_007;
        long low = Math.min(n, target / 2); // 1..target/2
        long high = n - low; // target, target+1, ...
        long sum = low * (low + 1) / 2 + high * target + high * (high - 1) / 2; // fits in a long
        return (int) (sum % mod);
    }
}
