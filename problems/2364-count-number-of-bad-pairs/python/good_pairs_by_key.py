class Solution:
    def countBadPairs(self, nums: List[int]) -> int:
        seen, good = Counter(), 0  # seen: nums[i] - i -> how many so far
        for i, x in enumerate(nums):
            good += seen[x - i]  # good pairs with every earlier equal key
            seen[x - i] += 1
        n = len(nums)
        return n * (n - 1) // 2 - good  # all pairs minus the good ones
