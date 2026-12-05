class Solution:
    def minMoves(self, nums: List[int], limit: int) -> int:
        n = len(nums)
        diff = [0] * (2 * limit + 2)  # changes in "moves needed" as the target sum T grows
        for i in range(n // 2):
            a, b = sorted((nums[i], nums[n - 1 - i]))
            diff[2] += 2  # by default, both numbers must change
            diff[a + 1] -= 1  # from a + 1 on, changing only b is enough ...
            diff[a + b] -= 1  # ... and at exactly a + b nothing changes
            diff[a + b + 1] += 1
            diff[b + limit + 1] += 1  # above b + limit, both must change again
        best, moves = inf, 0
        for t in range(2, 2 * limit + 1):
            moves += diff[t]
            best = min(best, moves)
        return best
