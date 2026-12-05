class Solution:
    def smallestRangeII(self, nums: List[int], k: int) -> int:
        best = inf
        for signs in product((k, -k), repeat=len(nums)):
            values = [x + s for x, s in zip(nums, signs)]
            best = min(best, max(values) - min(values))
        return best
