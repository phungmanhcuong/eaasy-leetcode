class Solution {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int[] rightMin = new int[n]; // smallest value to the right of i
        rightMin[n - 1] = Integer.MAX_VALUE;
        for (int i = n - 2; i >= 0; i--) {
            rightMin[i] = Math.min(rightMin[i + 1], nums[i + 1]);
        }
        int leftMax = nums[0]; // largest value to the left of i
        int total = 0;
        for (int i = 1; i < n - 1; i++) {
            if (leftMax < nums[i] && nums[i] < rightMin[i]) {
                total += 2; // bigger than everything before, smaller than everything after
            } else if (nums[i - 1] < nums[i] && nums[i] < nums[i + 1]) {
                total += 1; // only between its neighbours
            }
            leftMax = Math.max(leftMax, nums[i]);
        }
        return total;
    }
}
