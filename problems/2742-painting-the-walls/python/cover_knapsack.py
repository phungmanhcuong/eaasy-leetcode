class Solution:
    def paintWalls(self, cost: List[int], time: List[int]) -> int:
        n = len(cost)
        best = [0] + [inf] * n  # best[c]: cheapest paid set covering at least c walls
        for c_i, t_i in zip(cost, time):
            for c in range(n, 0, -1):  # each wall paid for at most once
                best[c] = min(best[c], best[max(0, c - t_i - 1)] + c_i)  # covers itself + t_i free walls
        return best[n]
