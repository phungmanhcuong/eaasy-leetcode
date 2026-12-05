class Solution:
    def minDifficulty(self, jobDifficulty: List[int], d: int) -> int:
        n = len(jobDifficulty)
        if n < d:
            return -1  # every day needs at least one job
        best = [0] + [inf] * n  # best[i]: least difficulty for the first i jobs, using the days so far
        for day in range(1, d + 1):
            nxt = [inf] * (n + 1)
            for i in range(day, n + 1):
                hardest = 0
                for j in range(i, day - 1, -1):  # today does jobs j-1 .. i-1
                    hardest = max(hardest, jobDifficulty[j - 1])
                    nxt[i] = min(nxt[i], best[j - 1] + hardest)
            best = nxt
        return best[n]
