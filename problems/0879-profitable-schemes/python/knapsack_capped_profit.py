class Solution:
    def profitableSchemes(self, n: int, minProfit: int, group: List[int], profit: List[int]) -> int:
        mod = 1_000_000_007
        # ways[m][p]: subsets of the crimes seen so far using exactly m members with profit p,
        # where p == minProfit stands for "minProfit or more"
        ways = [[0] * (minProfit + 1) for _ in range(n + 1)]
        ways[0][0] = 1
        for g, pr in zip(group, profit):
            for m in range(n - g, -1, -1):  # downwards in members: each crime is used at most once
                row, target = ways[m], ways[m + g]
                for p in range(minProfit, -1, -1):
                    if row[p]:
                        np = min(minProfit, p + pr)  # profit beyond the requirement is all the same
                        target[np] = (target[np] + row[p]) % mod
        return sum(ways[m][minProfit] for m in range(n + 1)) % mod
