class Solution:
    def minCost(self, nums: List[int]) -> int:
        n = len(nums)
        best, i = inf, 0
        while i < n:
            j = i
            while j + 1 < n and nums[j + 1] == nums[i]:
                j += 1  # the run of equal values is nums[i .. j]
            if i == 0 and j == n - 1:
                return 0  # already all equal
            v = nums[i]
            left_ok = i == 0 or 1 <= i <= n - 2  # nothing on the left, or a prefix operation at i
            right_ok = j == n - 1 or 1 <= j <= n - 2  # nothing on the right, or a suffix operation at j
            if left_ok and right_ok:
                best = min(best, (i * v if i else 0) + ((n - 1 - j) * v if j < n - 1 else 0))
            i = j + 1
        return best
