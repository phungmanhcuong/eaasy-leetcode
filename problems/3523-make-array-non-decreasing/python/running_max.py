class Solution:
    def maximumPossibleSize(self, nums: List[int]) -> int:
        count = top = 0  # top: the largest number so far
        for x in nums:
            if x >= top:  # it can start a new block
                count += 1
                top = x
        return count
