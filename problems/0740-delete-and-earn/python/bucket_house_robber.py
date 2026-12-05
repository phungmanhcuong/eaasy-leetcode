class Solution:
    def deleteAndEarn(self, nums: List[int]) -> int:
        points = [0] * (max(nums) + 1)  # points[v]: total earned by taking every copy of v
        for x in nums:
            points[x] += x
        skip = take = 0  # best totals when the previous value was not taken / was taken
        for p in points:
            skip, take = max(skip, take), skip + p  # taking v forbids v - 1
        return max(skip, take)
