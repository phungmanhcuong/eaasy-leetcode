class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int n = nums.length;
        int[] rightMax = new int[n + 1]; // largest among nums[i ..]; 0 past the end
        for (int i = n - 1; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], nums[i]);
        }
        List<Integer> res = new ArrayList<>();
        int leftMax = 0; // largest among nums[.. i - 1]; numbers are at least 1
        for (int i = 0; i < n; i++) {
            if (nums[i] > leftMax || nums[i] > rightMax[i + 1]) {
                res.add(nums[i]); // beats one whole side
            }
            leftMax = Math.max(leftMax, nums[i]);
        }
        return res;
    }
}
