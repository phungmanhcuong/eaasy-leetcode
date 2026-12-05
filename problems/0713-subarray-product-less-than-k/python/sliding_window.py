class Solution:
    def numSubarrayProductLessThanK(self, nums: List[int], k: int) -> int:
        if k <= 1:
            return 0  # products are at least 1: nothing is strictly below k
        count = 0
        product = 1
        left = 0
        for right, x in enumerate(nums):
            product *= x
            while product >= k:
                product //= nums[left]  # drop elements from the left until the window is valid
                left += 1
            count += right - left + 1  # every valid subarray that ends at right
        return count
