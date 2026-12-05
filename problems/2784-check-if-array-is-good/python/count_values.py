class Solution:
    def isGood(self, nums: List[int]) -> bool:
        n = len(nums) - 1  # the array should be a permutation of 1..n with n twice
        return sorted(nums) == list(range(1, n + 1)) + [n]
