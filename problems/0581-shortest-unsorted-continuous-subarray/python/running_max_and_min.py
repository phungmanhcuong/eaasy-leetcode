class Solution:
    def findUnsortedSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        end = -1  # last index holding a value smaller than something before it
        biggest = -inf
        for i in range(n):
            if nums[i] < biggest:
                end = i  # out of place: a larger value stands to its left
            else:
                biggest = nums[i]
        if end == -1:
            return 0  # already sorted
        start = 0  # first index holding a value larger than something after it
        smallest = inf
        for i in range(n - 1, -1, -1):
            if nums[i] > smallest:
                start = i  # out of place: a smaller value stands to its right
            else:
                smallest = nums[i]
        return end - start + 1
