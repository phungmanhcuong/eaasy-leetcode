class Solution:
    def minimumMountainRemovals(self, nums: List[int]) -> int:
        n = len(nums)
        up = [1] * n  # longest strictly increasing subsequence ending at i
        down = [1] * n  # longest strictly decreasing subsequence starting at i
        for i in range(n):
            for j in range(i):
                if nums[j] < nums[i]:
                    up[i] = max(up[i], up[j] + 1)
        for i in range(n - 1, -1, -1):
            for j in range(i + 1, n):
                if nums[j] < nums[i]:
                    down[i] = max(down[i], down[j] + 1)
        # a real peak needs something on both sides
        keep = max(up[i] + down[i] - 1 for i in range(1, n - 1) if up[i] > 1 and down[i] > 1)
        return n - keep
