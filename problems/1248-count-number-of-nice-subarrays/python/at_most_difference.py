class Solution:
    def numberOfSubarrays(self, nums: List[int], k: int) -> int:
        def at_most(limit: int) -> int:
            """Subarrays with at most `limit` odd numbers."""
            if limit < 0:
                return 0
            count = odd = left = 0
            for right, x in enumerate(nums):
                odd += x & 1
                while odd > limit:
                    odd -= nums[left] & 1
                    left += 1
                count += right - left + 1
            return count

        return at_most(k) - at_most(k - 1)
