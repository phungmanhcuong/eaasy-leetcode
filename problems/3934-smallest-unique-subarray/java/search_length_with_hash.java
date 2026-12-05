class Solution {
    private static final long M1 = 1_000_000_007L;
    private static final long M2 = 998_244_353L;
    private static final long B = 100_003L;

    public int smallestUniqueSubarray(int[] nums) {
        int lo = 1;
        int hi = nums.length; // the whole array is always unique
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (hasUnique(nums, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Does some subarray of length len appear exactly once? */
    private boolean hasUnique(int[] nums, int len) {
        long p1 = 1;
        long p2 = 1;
        for (int i = 0; i < len; i++) {
            p1 = p1 * B % M1; // B^len, to drop the left element
            p2 = p2 * B % M2;
        }
        Map<Long, Integer> count = new HashMap<>();
        long h1 = 0;
        long h2 = 0;
        for (int i = 0; i < nums.length; i++) {
            h1 = (h1 * B + nums[i]) % M1;
            h2 = (h2 * B + nums[i]) % M2;
            if (i >= len) {
                h1 = ((h1 - nums[i - len] * p1) % M1 + M1) % M1;
                h2 = ((h2 - nums[i - len] * p2) % M2 + M2) % M2;
            }
            if (i >= len - 1) {
                count.merge(h1 * M2 + h2, 1, Integer::sum); // the pair of hashes as one key
            }
        }
        for (int c : count.values()) {
            if (c == 1) {
                return true;
            }
        }
        return false;
    }
}
