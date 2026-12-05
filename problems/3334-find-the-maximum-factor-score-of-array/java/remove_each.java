class Solution {
    public long maxScore(int[] nums) {
        int n = nums.length;
        long best = 0;
        for (int skip = -1; skip < n; skip++) { // -1 = remove nothing
            long g = 0;
            long l = 1;
            boolean any = false;
            for (int i = 0; i < n; i++) {
                if (i == skip) {
                    continue;
                }
                g = gcd(g, nums[i]);
                l = l / gcd(l, nums[i]) * nums[i];
                any = true;
            }
            if (any) {
                best = Math.max(best, g * l); // an empty array scores 0
            }
        }
        return best;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
