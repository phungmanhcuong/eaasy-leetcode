class Solution {
    public long numGoodSubarrays(int[] nums, int k) {
        Map<Long, Long> seen = new HashMap<>(); // prefix remainder -> how many prefixes
        seen.put(0L, 1L);
        long prefix = 0;
        long total = 0;
        for (int x : nums) {
            prefix = (prefix + x) % k;
            long have = seen.getOrDefault(prefix, 0L);
            total += have; // subarrays ending here with sum divisible by k
            seen.put(prefix, have + 1);
        }
        int n = nums.length;
        int i = 0;
        while (i < n) { // remove repeats inside runs of equal numbers
            int j = i;
            while (j < n && nums[j] == nums[i]) {
                j++;
            }
            long run = j - i;
            for (long len = 1; len <= run; len++) {
                if (len * nums[i] % k == 0) {
                    total -= run - len; // run - len + 1 copies, keep one
                }
            }
            i = j;
        }
        return total;
    }
}
