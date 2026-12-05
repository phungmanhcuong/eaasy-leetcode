class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        for (int a = 0; a < n - 3; a++) {
            if (a > 0 && nums[a] == nums[a - 1]) {
                continue; // same first value as before
            }
            for (int b = a + 1; b < n - 2; b++) {
                if (b > a + 1 && nums[b] == nums[b - 1]) {
                    continue; // same second value as before
                }
                long rest = (long) target - nums[a] - nums[b]; // long: four values near 1e9 overflow int
                int lo = b + 1;
                int hi = n - 1;
                while (lo < hi) {
                    long sum = (long) nums[lo] + nums[hi];
                    if (sum < rest) {
                        lo++;
                    } else if (sum > rest) {
                        hi--;
                    } else {
                        res.add(Arrays.asList(nums[a], nums[b], nums[lo], nums[hi]));
                        lo++;
                        hi--;
                        while (lo < hi && nums[lo] == nums[lo - 1]) {
                            lo++;
                        }
                        while (lo < hi && nums[hi] == nums[hi + 1]) {
                            hi--;
                        }
                    }
                }
            }
        }
        return res;
    }
}
