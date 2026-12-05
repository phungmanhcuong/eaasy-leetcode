class Solution:
    def isIdealPermutation(self, nums: List[int]) -> bool:
        # displaced by two or more: some inversion is not local
        return all(abs(x - i) <= 1 for i, x in enumerate(nums))
