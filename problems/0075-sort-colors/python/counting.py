class Solution:
    def sortColors(self, nums: List[int]) -> None:
        count = [0, 0, 0]
        for x in nums:
            count[x] += 1
        nums[:] = [0] * count[0] + [1] * count[1] + [2] * count[2]  # write into the caller's list
