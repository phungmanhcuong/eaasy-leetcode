class Solution:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        n = len(nums)
        prefix = [0] * (n + 1)  # prefix[i]: sum of the first i values; rising, since values are positive
        for i, x in enumerate(nums):
            prefix[i + 1] = prefix[i] + x
        best = inf
        for start in range(n):
            # the window start..end-1 works when prefix[end] >= prefix[start] + target
            end = bisect_left(prefix, prefix[start] + target, start + 1)
            if end <= n:
                best = min(best, end - start)
        return 0 if best == inf else best
