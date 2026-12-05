class Solution:
    def canChoose(self, groups: List[List[int]], nums: List[int]) -> bool:
        pos = 0  # where the search for the next group starts
        for g in groups:
            while pos + len(g) <= len(nums) and nums[pos : pos + len(g)] != g:
                pos += 1
            if pos + len(g) > len(nums):
                return False
            pos += len(g)  # the next group must start after this one
        return True
