class Solution:
    def minMergeCost(self, lists: List[List[int]]) -> int:
        k = len(lists)
        full = (1 << k) - 1
        length, med = [0] * (1 << k), [0] * (1 << k)  # size and median of the set merged together
        for s in range(1, full + 1):
            merged = sorted(x for i in range(k) if s >> i & 1 for x in lists[i])
            length[s] = len(merged)
            med[s] = merged[(len(merged) - 1) // 2]  # the left middle
        best = [0] * (1 << k)  # cheapest way to merge the lists in the set into one
        for s in range(1, full + 1):
            if s & (s - 1) == 0:
                continue  # a single list costs nothing
            b_best = inf
            a = (s - 1) & s
            while a:
                b = s ^ a
                if a > b:  # each split once
                    b_best = min(b_best, best[a] + best[b] + length[a] + length[b] + abs(med[a] - med[b]))
                a = (a - 1) & s
            best[s] = b_best
        return best[full]
