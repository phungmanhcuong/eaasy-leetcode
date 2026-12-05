class Solution:
    def subarraysWithKDistinct(self, nums: List[int], k: int) -> int:
        def at_most(limit: int) -> int:
            """Number of subarrays with at most `limit` different values."""
            count = defaultdict(int)
            left = total = 0
            for right, x in enumerate(nums):
                count[x] += 1
                while len(count) > limit:
                    y = nums[left]
                    count[y] -= 1
                    if count[y] == 0:
                        del count[y]
                    left += 1
                total += right - left + 1  # every start in [left, right] gives a valid subarray ending here
            return total

        return at_most(k) - at_most(k - 1)
