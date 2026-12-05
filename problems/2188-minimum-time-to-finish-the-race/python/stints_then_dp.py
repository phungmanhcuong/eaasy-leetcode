class Solution:
    def minimumFinishTime(self, tires: List[List[int]], changeTime: int, numLaps: int) -> int:
        stint = [inf] * 20  # stint[k]: the cheapest k laps on one tire
        for f, r in tires:
            lap, total, k = f, 0, 1
            while k < 20 and lap <= changeTime + f:  # a slower lap than a change is never worth it
                total += lap
                stint[k] = min(stint[k], total)
                lap *= r
                k += 1
        best = [0] * (numLaps + 1)  # best[i]: the least time for i laps
        best[0] = -changeTime  # the first tire needs no change
        for i in range(1, numLaps + 1):
            best[i] = min(best[i - k] + changeTime + stint[k] for k in range(1, min(i, 19) + 1))
        return best[numLaps]
