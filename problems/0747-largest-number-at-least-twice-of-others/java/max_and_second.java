class Solution {
    public int dominantIndex(int[] nums) {
        int best = -1; // index of the largest value
        int second = -1; // value of the second largest
        for (int i = 0; i < nums.length; i++) {
            if (best < 0 || nums[i] > nums[best]) {
                if (best >= 0) {
                    second = nums[best]; // the old maximum becomes the runner-up
                }
                best = i;
            } else if (nums[i] > second) {
                second = nums[i];
            }
        }
        return nums[best] >= 2 * second ? best : -1; // beating the runner-up is enough
    }
}
