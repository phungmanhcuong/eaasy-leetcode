class Solution:
    def minOperations(self, nums: List[int], sum: int) -> int:
        target = sum
        best = [0] + [inf] * target  # fewest operations to make each total from the elements so far
        for x in nums:
            cost = {}  # value -> fewest operations to reach it
            base, b = x, 0
            while base > 0:  # b halvings first
                v, a = base, 0
                while v <= target:  # then a doublings
                    cost[v] = min(cost.get(v, inf), a + b)
                    v, a = v * 2, a + 1
                base, b = base // 2, b + 1
            nxt = best[:]  # skip this element
            for v, c in cost.items():
                shifted = [s + c for s in best[:target + 1 - v]]
                nxt[v:] = [min(p, q) for p, q in zip(nxt[v:], shifted)]
            best = nxt
        return -1 if best[target] == inf else best[target]
