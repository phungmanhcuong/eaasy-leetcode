class Solution:
    def findLHS(self, nums: List[int]) -> int:
        a = sorted(nums)
        best = 0
        left = 0
        for right, x in enumerate(a):
            while x - a[left] > 1:
                left += 1  # the window may span at most two neighbouring values
            if x - a[left] == 1:
                best = max(best, right - left + 1)
        return best
