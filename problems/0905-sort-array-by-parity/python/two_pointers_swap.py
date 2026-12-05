class Solution:
    def sortArrayByParity(self, nums: List[int]) -> List[int]:
        a = nums[:]
        lo, hi = 0, len(a) - 1
        while lo < hi:
            if a[lo] % 2 == 0:
                lo += 1  # already on the correct side
            elif a[hi] % 2 == 1:
                hi -= 1
            else:
                a[lo], a[hi] = a[hi], a[lo]  # an odd value on the left, an even one on the right: exchange
                lo += 1
                hi -= 1
        return a
