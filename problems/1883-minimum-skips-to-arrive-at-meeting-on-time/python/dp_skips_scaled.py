class Solution:
    def minSkips(self, dist: List[int], speed: int, hoursBefore: int) -> int:
        n = len(dist)
        best = [0] + [inf] * n  # best[j]: earliest arrival (in 1/speed hours) using j skips
        for i, d in enumerate(dist):
            nxt = [inf] * (n + 1)
            for j in range(i + 1):
                if best[j] == inf:
                    continue
                arrive = best[j] + d
                rested = arrive if i == n - 1 else -(-arrive // speed) * speed  # wait for the next whole hour
                nxt[j] = min(nxt[j], rested)
                nxt[j + 1] = min(nxt[j + 1], arrive)  # skip the rest
            best = nxt
        return next((j for j in range(n + 1) if best[j] <= hoursBefore * speed), -1)
