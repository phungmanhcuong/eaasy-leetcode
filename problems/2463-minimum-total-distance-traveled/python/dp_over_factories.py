class Solution:
    def minimumTotalDistance(self, robot: List[int], factory: List[List[int]]) -> int:
        robots = sorted(robot)
        n = len(robots)
        best = [0] + [inf] * n  # best[i]: least distance for the first i robots
        for pos, limit in sorted(factory):
            nxt = best[:]  # this factory fixes nobody
            for i in range(1, n + 1):
                walk = 0
                for t in range(1, min(limit, i) + 1):  # it fixes robots i - t .. i - 1
                    walk += abs(robots[i - t] - pos)
                    nxt[i] = min(nxt[i], best[i - t] + walk)
            best = nxt
        return best[n]
