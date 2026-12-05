class Solution:
    def getMaxLen(self, nums: List[int]) -> int:
        pos = neg = best = 0  # longest subarray ending here with a positive / negative product
        for x in nums:
            if x == 0:
                pos = neg = 0  # nothing can continue through a zero
            elif x > 0:
                pos, neg = pos + 1, (neg + 1 if neg else 0)
            else:  # a negative number flips the sign
                pos, neg = (neg + 1 if neg else 0), pos + 1
            best = max(best, pos)
        return best
