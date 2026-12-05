class Solution {
    public long maxGCDScore(int[] nums, int k) {
        int n = nums.length;
        int[] twos = new int[n]; // how many times 2 divides each number
        for (int i = 0; i < n; i++) {
            twos[i] = Integer.numberOfTrailingZeros(nums[i]);
        }
        long best = 0;
        for (int i = 0; i < n; i++) {
            long g = 0;
            int low = Integer.MAX_VALUE; // the smallest power of 2 so far
            int lowCount = 0; // numbers with exactly that power
            for (int j = i; j < n; j++) {
                g = gcd(g, nums[j]);
                if (twos[j] < low) {
                    low = twos[j];
                    lowCount = 1;
                } else if (twos[j] == low) {
                    lowCount++;
                }
                long score = (j - i + 1) * g;
                if (lowCount <= k) {
                    score *= 2; // double those numbers: the gcd doubles too
                }
                best = Math.max(best, score);
            }
        }
        return best;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
