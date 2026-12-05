class Solution:
    def maximizeSum(self, nums: List[int], k: int) -> int:
        gains = sorted((int("".join(sorted(str(x), reverse=True))) - x for x in nums), reverse=True)  # largest digits first
        return sum(nums) + sum(gains[:k])  # the k biggest gains (all are 0 or more)
