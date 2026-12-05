class Solution:
    def numSubarrayBoundedMax(self, nums: List[int], left: int, right: int) -> int:
        count = 0
        last_too_big = -1  # last index with nums[i] > right: a valid subarray must start after it
        last_in_range = -1  # last index with nums[i] >= left: a valid subarray must contain such an element
        for i, x in enumerate(nums):
            if x > right:
                last_too_big = i
            if x >= left:
                last_in_range = i
            # subarrays ending at i: start in (last_too_big, last_in_range]
            count += max(0, last_in_range - last_too_big)
        return count
