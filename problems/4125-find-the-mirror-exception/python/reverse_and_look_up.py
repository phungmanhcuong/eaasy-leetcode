class Solution:
    def findMirrorException(self, nums: List[int]) -> int:
        present = set(nums)
        return next((x for x in nums if int(str(x)[::-1]) not in present), -1)  # leading zeros vanish in int()
