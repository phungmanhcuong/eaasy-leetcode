class Solution:
    def maxProfit(self, n: int, present: List[int], future: List[int], hierarchy: List[List[int]], budget: int) -> int:
        kids = defaultdict(list)
        for boss, emp in hierarchy:
            kids[boss].append(emp)

        def merge(a, b):
            """Best profit from two independent groups sharing a budget."""
            return [max(a[x] + b[c - x] for x in range(c + 1)) for c in range(budget + 1)]

        def solve(v):
            """res[b][c]: best profit in v's team with at most c spent; b = 1 if v's boss bought."""
            skip = [0] * (budget + 1)  # v does not buy: children see "boss did not buy"
            take = [0] * (budget + 1)  # v buys: children see "boss bought"
            for c in kids[v]:
                child = solve(c)
                skip = merge(skip, child[0])
                take = merge(take, child[1])
            res = []
            for b in (0, 1):
                cost = present[v - 1] // 2 if b else present[v - 1]  # half price if the boss bought
                gain = future[v - 1] - cost
                res.append([max(skip[c], take[c - cost] + gain) if c >= cost else skip[c]
                            for c in range(budget + 1)])
            return res

        return solve(1)[0][budget]
