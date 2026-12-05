class Solution:
    def semiOrderedPermutation(self, nums: List[int]) -> int:
        n = len(nums)
        one, last = nums.index(1), nums.index(n)
        swaps = one + (n - 1 - last)  # 1 walks to the front, n walks to the back
        return swaps - 1 if one > last else swaps  # they pass each other: one swap moves both
