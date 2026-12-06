class Solution:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        if n < 3:
            return -1  # a mountain needs a peak with numbers on both sides
        max_v = max(nums) + n  # higher values never help
        down = [None] * n  # down[i][v]: nums[i:] strictly falling, starting with value v
        for i in range(n - 1, -1, -1):
            row, best_below, x = [inf] * (max_v + 1), inf, nums[i]
            nxt = down[i + 1] if i < n - 1 else None
            for v in range(1, max_v + 1):
                rest = 0 if nxt is None else best_below
                row[v] = rest + abs(x - v)
                if nxt is not None and nxt[v] < best_below:
                    best_below = nxt[v]  # now u = v is allowed for the next v
            down[i] = row
        answer = inf
        up = None  # up[v]: nums[:i + 1] strictly rising, ending with value v
        for i, x in enumerate(nums):
            row, best_below = [inf] * (max_v + 1), inf
            for v in range(1, max_v + 1):
                rest = 0 if up is None else best_below
                row[v] = rest + abs(x - v)
                if up is not None and up[v] < best_below:
                    best_below = up[v]
            up = row
            if 1 <= i <= n - 2:  # i as the peak
                d = down[i]
                answer = min(answer, min(up[v] + d[v] - abs(x - v) for v in range(1, max_v + 1)))
        return -1 if answer == inf else answer
