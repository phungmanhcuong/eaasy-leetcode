class Solution {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int lo = 0; // index of the smallest value among the allowed partners
        int hi = 0; // index of the largest value among them
        for (int j = indexDifference; j < nums.length; j++) {
            int i = j - indexDifference; // this index just became far enough from j
            if (nums[i] < nums[lo]) {
                lo = i;
            }
            if (nums[i] > nums[hi]) {
                hi = i;
            }
            if (nums[j] - nums[lo] >= valueDifference) {
                return new int[] {lo, j};
            }
            if (nums[hi] - nums[j] >= valueDifference) {
                return new int[] {hi, j};
            }
        }
        return new int[] {-1, -1};
    }
}
