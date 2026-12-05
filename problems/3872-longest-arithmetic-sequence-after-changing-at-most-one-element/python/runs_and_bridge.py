class Solution:
    def longestArithmetic(self, nums: List[int]) -> int:
        n = len(nums)
        d = [nums[i + 1] - nums[i] for i in range(n - 1)]  # neighbour differences
        m = len(d)
        end_run, start_run = [1] * m, [1] * m  # equal differences ending / starting at i
        for i in range(1, m):
            if d[i] == d[i - 1]:
                end_run[i] = end_run[i - 1] + 1
        for i in range(m - 2, -1, -1):
            if d[i] == d[i + 1]:
                start_run[i] = start_run[i + 1] + 1
        best = min(n, max(end_run) + 2)  # a run, plus one changed number next to it
        for i in range(1, n - 1):  # change nums[i] to the average of its neighbours
            gap = nums[i + 1] - nums[i - 1]
            if gap % 2:
                continue
            step = gap // 2
            left = end_run[i - 2] if i >= 2 and d[i - 2] == step else 0
            right = start_run[i + 1] if i + 1 < m and d[i + 1] == step else 0
            best = max(best, left + right + 3)  # two new differences, plus one for the count of numbers
        return best
