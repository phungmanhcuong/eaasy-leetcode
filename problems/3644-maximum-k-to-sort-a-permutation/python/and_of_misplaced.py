class Solution:
    def sortPermutation(self, nums: List[int]) -> int:
        k = -1  # all bits set: nothing misplaced yet
        for i, x in enumerate(nums):
            if x != i:
                k &= x  # every misplaced number must contain k
        return 0 if k == -1 else k
