class Solution:
    def solveQueries(self, nums: List[int], queries: List[int]) -> List[int]:
        n = len(nums)
        where = defaultdict(list)
        for i, x in enumerate(nums):
            where[x].append(i)
        best = [-1] * n  # -1: no other equal value
        for pos in where.values():
            m = len(pos)
            if m == 1:
                continue
            for t, i in enumerate(pos):
                for j in (pos[t - 1], pos[(t + 1) % m]):  # neighbours in the group, wrapping around
                    d = abs(i - j)
                    d = min(d, n - d)  # either way round
                    if best[i] == -1 or d < best[i]:
                        best[i] = d
        return [best[q] for q in queries]
