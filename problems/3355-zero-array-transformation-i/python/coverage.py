class Solution:
    def isZeroArray(self, nums: List[int], queries: List[List[int]]) -> bool:
        diff = [0] * (len(nums) + 1)
        for l, r in queries:
            diff[l] += 1
            diff[r + 1] -= 1
        cover = 0  # queries covering index i
        for i, x in enumerate(nums):
            cover += diff[i]
            if cover < x:
                return False  # not enough queries to lower it to 0
        return True
