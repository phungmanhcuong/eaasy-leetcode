class Solution:
    def minOperations(self, nums: List[int], sum: int) -> int:
        target = sum
        best = [0] + [inf] * target  # fewest operations to make each total from the elements so far
        for x in nums:
            cost = {}  # value -> fewest operations to reach it
            v, t = x, 0
            while v <= target:
                cost[v] = min(cost.get(v, inf), t)  # doublings only
                v, t = v * 2, t + 1
            v, t = x // 2, 1
            while v > 0:
                if v <= target:
                    cost[v] = min(cost.get(v, inf), t)  # halvings only
                v, t = v // 2, t + 1
            nxt = best[:]  # skip this element
            for v, c in cost.items():
                shifted = [b + c for b in best[:target + 1 - v]]
                nxt[v:] = [min(a, b) for a, b in zip(nxt[v:], shifted)]
            best = nxt
        return -1 if best[target] == inf else best[target]
