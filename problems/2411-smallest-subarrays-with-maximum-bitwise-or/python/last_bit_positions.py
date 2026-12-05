class Solution:
    def smallestSubarrays(self, nums: List[int]) -> List[int]:
        n = len(nums)
        nearest = [-1] * 31  # nearest index at or after i that has each bit
        res = [0] * n
        for i in range(n - 1, -1, -1):
            for b in range(31):
                if nums[i] >> b & 1:
                    nearest[b] = i
            res[i] = max(i, max(nearest)) - i + 1  # must include every bit available from i on
        return res
