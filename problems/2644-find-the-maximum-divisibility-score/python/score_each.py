class Solution:
    def maxDivScore(self, nums: List[int], divisors: List[int]) -> int:
        return min(divisors, key=lambda d: (-sum(x % d == 0 for x in nums), d))  # highest score, then smallest
