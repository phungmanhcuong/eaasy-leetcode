class Solution:
    def maxFrequency(self, nums: List[int], k: int, numOperations: int) -> int:
        a = sorted(nums)
        best = 0
        for x in a:
            for v in (x, x + k):  # a present value, or the edge of x's reach
                near = bisect_right(a, v + k) - bisect_left(a, v - k)  # numbers within k of v
                equal = bisect_right(a, v) - bisect_left(a, v)
                best = max(best, equal + min(numOperations, near - equal))
        return best
