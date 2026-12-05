class Solution {
    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        long total = (long) n * (n + 1) / 2; // number of subarrays
        long need = (total + 1) / 2; // the median's position (smaller middle)
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (atMost(nums, mid) >= need) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Number of subarrays with at most d different values. */
    private long atMost(int[] nums, int d) {
        Map<Integer, Integer> count = new HashMap<>();
        long total = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            count.merge(nums[right], 1, Integer::sum);
            while (count.size() > d) {
                if (count.merge(nums[left], -1, Integer::sum) == 0) {
                    count.remove(nums[left]);
                }
                left++;
            }
            total += right - left + 1; // every start from left to right works
        }
        return total;
    }
}
