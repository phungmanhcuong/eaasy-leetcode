class Solution:
    def numSubarraysWithSum(self, nums: List[int], goal: int) -> int:
        def at_most(limit: int) -> int:
            """Number of subarrays whose sum is at most `limit`."""
            if limit < 0:
                return 0
            count = total = left = 0
            for right, x in enumerate(nums):
                total += x
                while total > limit:
                    total -= nums[left]
                    left += 1
                count += right - left + 1  # every start in [left, right] works for this end
            return count

        return at_most(goal) - at_most(goal - 1)
