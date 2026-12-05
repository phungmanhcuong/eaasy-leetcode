class Solution:
    def minimumSubstringsInPartition(self, s: str) -> int:
        n = len(s)
        best = [0] + [inf] * n  # best[i]: fewest balanced pieces for s[:i]
        for i in range(1, n + 1):
            count = Counter()
            top = 0
            for j in range(i - 1, -1, -1):  # the last piece is s[j:i]
                count[s[j]] += 1
                top = max(top, count[s[j]])
                if top * len(count) == i - j:  # every letter appears equally often
                    best[i] = min(best[i], best[j] + 1)
        return best[n]
