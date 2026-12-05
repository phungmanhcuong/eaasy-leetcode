class Solution:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        count = total = left = 0
        for right, x in enumerate(nums):
            total += x
            while total * (right - left + 1) >= k:
                total -= nums[left]  # too big: drop numbers from the left
                left += 1
            count += right - left + 1  # every start from left to right works
        return count
