class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        return countMaxAtMost(nums, right) - countMaxAtMost(nums, left - 1);
    }

    /** Number of subarrays whose every element (hence the maximum) is <= bound. */
    private int countMaxAtMost(int[] nums, int bound) {
        int count = 0;
        int run = 0; // length of the current run of elements <= bound
        for (int x : nums) {
            run = x <= bound ? run + 1 : 0;
            count += run; // subarrays ending here
        }
        return count;
    }
}
