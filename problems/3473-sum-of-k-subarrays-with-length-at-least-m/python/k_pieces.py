class Solution:
    def maxSum(self, nums: List[int], k: int, m: int) -> int:
        n = len(nums)
        prefix = [0, *accumulate(nums)]
        prev = [0] * (n + 1)  # best with t - 1 pieces inside the first i numbers
        for t in range(1, k + 1):
            cur = [-inf] * (n + 1)
            run = -inf  # max of prev[j] - prefix[j] over allowed starts j
            for i in range(t * m, n + 1):
                j = i - m  # the newest start that leaves a piece of length m
                run = max(run, prev[j] - prefix[j])
                cur[i] = max(cur[i - 1], run + prefix[i])  # skip i, or the t-th piece ends at i
            prev = cur
        return prev[n]
