class Solution {
    public int minimumCost(int[] nums) {
        int a = Integer.MAX_VALUE; // smallest after index 0
        int b = Integer.MAX_VALUE; // second smallest
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < a) {
                b = a;
                a = nums[i];
            } else if (nums[i] < b) {
                b = nums[i];
            }
        }
        return nums[0] + a + b;
    }
}
