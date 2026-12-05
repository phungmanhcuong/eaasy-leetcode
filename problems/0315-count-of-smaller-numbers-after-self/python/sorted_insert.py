class Solution:
    def countSmaller(self, nums: List[int]) -> List[int]:
        seen = []  # the values to the right of the current index, sorted
        res = [0] * len(nums)
        for i in range(len(nums) - 1, -1, -1):
            pos = bisect_left(seen, nums[i])  # exactly pos values are strictly smaller
            res[i] = pos
            seen.insert(pos, nums[i])  # O(n) shift, done in C
        return res
