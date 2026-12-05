class Solution:
    def findKDistantIndices(self, nums: List[int], key: int, k: int) -> List[int]:
        res, nxt = [], 0  # nxt: the smallest index not added yet
        for j, x in enumerate(nums):
            if x == key:
                start, end = max(nxt, j - k), min(len(nums) - 1, j + k)
                res.extend(range(start, end + 1))  # within k of this key
                nxt = max(nxt, j + k + 1)
        return res
