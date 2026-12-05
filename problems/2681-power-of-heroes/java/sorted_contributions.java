class Solution {
    public int sumOfPower(int[] nums) {
        final long mod = 1_000_000_007;
        int[] a = nums.clone();
        Arrays.sort(a);
        long total = 0;
        long minSum = 0; // sum over earlier numbers of (number * how many groups it is the minimum of)
        for (int x : a) {
            long sq = (long) x * x % mod;
            total = (total + sq * ((x + minSum) % mod)) % mod; // x as the max: alone, or with an earlier minimum
            minSum = (minSum * 2 + x) % mod; // every earlier choice doubles; x itself can now be a minimum
        }
        return (int) total;
    }
}
