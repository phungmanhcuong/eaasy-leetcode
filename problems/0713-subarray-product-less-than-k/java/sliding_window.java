class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) {
            return 0; // products are at least 1: nothing is strictly below k
        }
        int count = 0;
        long product = 1;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];
            while (product >= k) {
                product /= nums[left++]; // drop elements from the left until the window is valid
            }
            count += right - left + 1; // every valid subarray that ends at right
        }
        return count;
    }
}
