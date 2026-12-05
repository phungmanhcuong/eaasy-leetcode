class Solution:
    def partitionArray(self, nums: List[int], k: int) -> int:
        groups, start = 0, None  # start: the smallest number in the current group
        for x in sorted(nums):
            if start is None or x - start > k:
                groups += 1  # x does not fit: it starts a new group
                start = x
        return groups
