class Solution:
    def sortArrayByParityII(self, nums: List[int]) -> List[int]:
        a = nums[:]
        odd = 1  # scans the odd indices for an even value
        for even in range(0, len(a), 2):
            if a[even] % 2 == 1:  # misplaced: an odd value at an even index
                while a[odd] % 2 == 1:
                    odd += 2  # a misplaced even value must exist: the counts are balanced
                a[even], a[odd] = a[odd], a[even]
        return a
