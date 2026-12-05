class Solution:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        need = [0] * n  # need[v]: nodes that must come before v
        for a, b in edges:
            need[b] |= 1 << a
        best = [-1] * (1 << n)
        best[0] = 0
        for mask in range(1 << n):
            if best[mask] < 0:
                continue  # not a valid start of an order
            pos = bin(mask).count("1") + 1  # the next place in the order
            for v in range(n):
                if not mask >> v & 1 and need[v] & mask == need[v]:
                    nxt = mask | 1 << v
                    best[nxt] = max(best[nxt], best[mask] + score[v] * pos)
        return best[-1]
