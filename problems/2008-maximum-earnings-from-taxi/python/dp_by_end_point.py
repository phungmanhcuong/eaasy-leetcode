class Solution:
    def maxTaxiEarnings(self, n: int, rides: List[List[int]]) -> int:
        ending_at = defaultdict(list)
        for start, end, tip in rides:
            ending_at[end].append((start, end - start + tip))
        best = [0] * (n + 1)  # best[p]: most money earned on reaching point p
        for p in range(2, n + 1):
            best[p] = best[p - 1]  # drive on without a passenger here
            for start, earn in ending_at[p]:
                best[p] = max(best[p], best[start] + earn)  # finish this ride at p
        return best[n]
