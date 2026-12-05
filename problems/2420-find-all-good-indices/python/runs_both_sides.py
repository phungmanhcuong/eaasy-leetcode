class Solution:
    def goodIndices(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        down, up = [1] * n, [1] * n  # non-increasing run ending at i / non-decreasing run starting at i
        for i in range(1, n):
            if nums[i] <= nums[i - 1]:
                down[i] = down[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if nums[i] <= nums[i + 1]:
                up[i] = up[i + 1] + 1
        return [i for i in range(k, n - k) if down[i - 1] >= k and up[i + 1] >= k]  # not counting i itself
