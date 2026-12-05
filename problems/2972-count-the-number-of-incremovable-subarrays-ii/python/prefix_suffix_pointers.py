class Solution:
    def incremovableSubarrayCount(self, nums: List[int]) -> int:
        n = len(nums)
        i = 0
        while i + 1 < n and nums[i] < nums[i + 1]:
            i += 1  # nums[0..i] is the longest increasing prefix
        if i == n - 1:
            return n * (n + 1) // 2  # already increasing: every subarray works
        count = i + 2  # keep no suffix: keep a prefix of length 0..i+1
        for j in range(n - 1, 0, -1):  # keep the suffix nums[j..]
            while i >= 0 and nums[i] >= nums[j]:
                i -= 1  # this prefix end is too big to sit before nums[j]
            count += i + 2  # prefix lengths 0..i+1 all fit
            if nums[j - 1] >= nums[j]:
                break  # the suffix cannot grow further left
        return count
