class Solution {
    public int sumOfFlooredPairs(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        long[] prefix = new long[max + 1]; // prefix[v]: how many numbers are <= v
        for (int x : nums) {
            prefix[x]++;
        }
        long[] count = prefix.clone();
        for (int v = 1; v <= max; v++) {
            prefix[v] += prefix[v - 1];
        }
        long total = 0;
        for (int x = 1; x <= max; x++) {
            if (count[x] == 0) {
                continue;
            }
            for (int k = 1; (long) k * x <= max; k++) { // numbers y with floor(y / x) = k
                int lo = k * x;
                int hi = (int) Math.min((long) (k + 1) * x - 1, max);
                total += count[x] * k * (prefix[hi] - prefix[lo - 1]);
            }
            total %= 1_000_000_007;
        }
        return (int) total;
    }
}
