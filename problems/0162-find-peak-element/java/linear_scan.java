class Solution {
    public int findPeakElement(int[] nums) {
        for (int i = 0; i + 1 < nums.length; i++) {
            if (nums[i] > nums[i + 1]) {
                return i; // the values rose all the way up to i (or i is 0) and now fall
            }
        }
        return nums.length - 1; // never fell: the last element is a peak
    }
}
