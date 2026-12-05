class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n = nums.length;
        int[] maxAfter = new int[n]; // maxAfter[i]: largest value at an index > i
        int max = Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            maxAfter[i] = max;
            max = Math.max(max, nums[i]);
        }
        int minBefore = Integer.MAX_VALUE; // smallest value at an index < j
        for (int j = 0; j < n; j++) {
            if (minBefore < nums[j] && nums[j] < maxAfter[j]) {
                return true; // nums[j] can be the middle of a triplet
            }
            minBefore = Math.min(minBefore, nums[j]);
        }
        return false;
    }
}
