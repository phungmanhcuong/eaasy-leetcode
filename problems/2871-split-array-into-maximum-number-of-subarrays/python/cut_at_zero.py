class Solution:
    def maxSubarrays(self, nums: List[int]) -> int:
        pieces, run = 0, -1  # run: AND of the current piece (-1 = all bits set = empty piece)
        for x in nums:
            run &= x
            if run == 0:
                pieces += 1  # this piece already scores 0: cut here
                run = -1
        return max(pieces, 1)  # AND of everything > 0: the whole array is the only best split
