class Solution:
    def findLongestChain(self, pairs: List[List[int]]) -> int:
        ps = sorted(pairs)
        best = [1] * len(ps)  # best[i]: longest chain whose last pair is i
        for i, (start, _) in enumerate(ps):
            for j in range(i):
                if ps[j][1] < start and best[j] + 1 > best[i]:
                    best[i] = best[j] + 1
        return max(best)
