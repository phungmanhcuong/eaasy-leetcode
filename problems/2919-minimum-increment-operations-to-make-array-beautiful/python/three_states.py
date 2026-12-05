class Solution:
    def minIncrementOperations(self, nums: List[int], k: int) -> int:
        a = b = c = 0  # cheapest cost with the last raised number at i-3, i-2, i-1
        for x in nums:
            here = min(a, b, c) + max(0, k - x)  # raise x; the one before is close enough
            a, b, c = b, c, here
        return min(a, b, c)  # one of the last three must be raised
