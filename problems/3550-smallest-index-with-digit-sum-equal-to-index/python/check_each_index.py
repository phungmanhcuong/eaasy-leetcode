class Solution:
    def smallestIndex(self, nums: List[int]) -> int:
        for i, x in enumerate(nums):
            if sum(map(int, str(x))) == i:
                return i  # the first match is the smallest
        return -1
