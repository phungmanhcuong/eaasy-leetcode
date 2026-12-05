class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        return kSum(nums, 0, 4, target);
    }

    /** All distinct groups of k values from the sorted nums[start..] that add up to target. */
    private List<List<Integer>> kSum(int[] nums, int start, int k, long target) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        if (n - start < k) {
            return res;
        }
        // the smallest possible sum is k times the first value, the largest k times the last: prune
        if ((long) nums[start] * k > target || (long) nums[n - 1] * k < target) {
            return res;
        }
        if (k == 2) {
            int lo = start;
            int hi = n - 1;
            while (lo < hi) {
                long sum = (long) nums[lo] + nums[hi];
                if (sum < target) {
                    lo++;
                } else if (sum > target) {
                    hi--;
                } else {
                    res.add(new ArrayList<>(List.of(nums[lo], nums[hi])));
                    lo++;
                    hi--;
                    while (lo < hi && nums[lo] == nums[lo - 1]) {
                        lo++;
                    }
                }
            }
            return res;
        }
        for (int i = start; i < n - k + 1; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            for (List<Integer> tail : kSum(nums, i + 1, k - 1, target - nums[i])) {
                tail.add(0, nums[i]);
                res.add(tail);
            }
        }
        return res;
    }
}
