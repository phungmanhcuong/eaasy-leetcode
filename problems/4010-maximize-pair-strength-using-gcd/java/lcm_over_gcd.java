class Solution {
    public long maxPairStrength(int[] nums) {
        long best = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                long g = gcd(nums[i], nums[j]);
                best = Math.max(best, (nums[i] / g) * (nums[j] / g)); // a * b / g^2
            }
        }
        return best;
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
