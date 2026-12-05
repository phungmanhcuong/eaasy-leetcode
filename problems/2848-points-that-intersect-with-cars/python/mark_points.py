class Solution:
    def numberOfPoints(self, nums: List[List[int]]) -> int:
        return len({p for start, end in nums for p in range(start, end + 1)})
