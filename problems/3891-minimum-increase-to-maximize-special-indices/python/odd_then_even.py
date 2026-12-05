class Solution:
    def minIncrease(self, nums: List[int]) -> int:
        n = len(nums)
        cost = [0] * n  # raise nums[i] just above both neighbours
        for i in range(1, n - 1):
            cost[i] = max(0, max(nums[i - 1], nums[i + 1]) + 1 - nums[i])
        if (n - 2) % 2 == 1:
            return sum(cost[1:n - 1:2])  # the only way to fit the most: 1, 3, 5, ...
        suffix_even = [0] * (n + 1)  # cost of the even indices from i on
        for i in range(n - 2, 0, -1):
            suffix_even[i] = suffix_even[i + 1] + (cost[i] if i % 2 == 0 else 0)
        best, prefix_odd = suffix_even[1], 0  # all even indices: 2, 4, ..., n - 2
        for i in range(1, n - 1, 2):  # odd indices up to i, then even indices from i + 3
            prefix_odd += cost[i]
            best = min(best, prefix_odd + suffix_even[min(i + 3, n)])
        return best
