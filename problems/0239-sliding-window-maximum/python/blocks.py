class Solution:
    def maxSlidingWindow(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        left = [0] * n  # left[i]: maximum from the start of i's block up to i
        right = [0] * n  # right[i]: maximum from i up to the end of i's block
        for i in range(n):
            left[i] = nums[i] if i % k == 0 else max(left[i - 1], nums[i])
        for i in range(n - 1, -1, -1):
            right[i] = nums[i] if i % k == k - 1 or i == n - 1 else max(right[i + 1], nums[i])
        # the window i..i+k-1 is a suffix of one block followed by a prefix of the next
        return [max(right[i], left[i + k - 1]) for i in range(n - k + 1)]
