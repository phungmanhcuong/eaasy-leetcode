class Solution:
    def longestMonotonicSubarray(self, nums: List[int]) -> int:
        up = down = best = 1  # increasing / decreasing run ending here
        for a, b in zip(nums, nums[1:]):
            up = up + 1 if b > a else 1
            down = down + 1 if b < a else 1
            best = max(best, up, down)
        return best
