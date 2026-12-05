class Solution:
    def minCost(self, source: str, target: str, rules: List[List[str]], costs: List[int]) -> int:
        n = len(source)
        best = [inf] * (n + 1)  # cheapest way to make source[:i] equal target[:i]
        best[0] = 0
        prepared = [(pat, rep, len(pat), cost + pat.count("*")) for (pat, rep), cost in zip(rules, costs)]
        for i in range(n):
            if best[i] == inf:
                continue
            if source[i] == target[i]:
                best[i + 1] = min(best[i + 1], best[i])  # leave this letter alone
            for pat, rep, length, price in prepared:
                if i + length > n or not target.startswith(rep, i):
                    continue
                if all(p == "*" or p == source[i + j] for j, p in enumerate(pat)):  # the original letter must match
                    best[i + length] = min(best[i + length], best[i] + price)
        return -1 if best[n] == inf else best[n]
