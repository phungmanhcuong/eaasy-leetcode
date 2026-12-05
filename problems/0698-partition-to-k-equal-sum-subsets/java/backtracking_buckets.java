class Solution {
    private int[] nums;
    private boolean[] used;
    private int target;

    public boolean canPartitionKSubsets(int[] input, int k) {
        int total = 0;
        for (int x : input) {
            total += x;
        }
        if (total % k != 0) {
            return false;
        }
        target = total / k;
        nums = input.clone();
        Arrays.sort(nums);
        for (int i = 0, j = nums.length - 1; i < j; i++, j--) { // decreasing: large numbers fail early
            int t = nums[i];
            nums[i] = nums[j];
            nums[j] = t;
        }
        if (nums[0] > target) {
            return false;
        }
        used = new boolean[nums.length];
        return fill(k, 0, 0);
    }

    /** Fill `buckets` more buckets; the current one holds `sum` and may take numbers from index `start` on. */
    private boolean fill(int buckets, int sum, int start) {
        if (buckets == 1) {
            return true; // the remaining numbers necessarily add up to the target
        }
        if (sum == target) {
            return fill(buckets - 1, 0, 0);
        }
        for (int i = start; i < nums.length; i++) {
            if (used[i] || sum + nums[i] > target) {
                continue;
            }
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1] && i - 1 >= start) {
                continue; // an equal number was just rejected in this position
            }
            used[i] = true;
            if (fill(buckets, sum + nums[i], i + 1)) {
                return true;
            }
            used[i] = false;
            if (sum == 0) {
                return false; // the largest unused number must go into some bucket: it failed in an empty one
            }
        }
        return false;
    }
}
