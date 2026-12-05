class Solution:
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        ivs = sorted(intervals)  # by start
        n = len(ivs)
        best = [1] * n  # best[i]: most non-overlapping intervals in a chain that ends with interval i
        for i in range(n):
            for j in range(i):
                if ivs[j][1] <= ivs[i][0] and best[j] + 1 > best[i]:
                    best[i] = best[j] + 1
        return n - max(best)
