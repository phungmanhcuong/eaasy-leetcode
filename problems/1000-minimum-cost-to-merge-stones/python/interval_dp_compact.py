class Solution:
    def mergeStones(self, stones: List[int], k: int) -> int:
        n = len(stones)
        if (n - 1) % (k - 1):
            return -1  # every merge removes k - 1 piles: n - 1 must be a multiple of k - 1
        prefix = list(accumulate(stones, initial=0))
        # cost[i][j]: cheapest way to merge stones[i..j] down to (j - i) % (k - 1) + 1 piles (as few as possible)
        cost = [[0] * n for _ in range(n)]
        for length in range(k, n + 1):
            for i in range(n - length + 1):
                j = i + length - 1
                # the left part [i..mid] collapses to exactly one pile
                best = min(cost[i][mid] + cost[mid + 1][j] for mid in range(i, j, k - 1))
                if (length - 1) % (k - 1) == 0:
                    best += prefix[j + 1] - prefix[i]  # k piles remain: the final merge costs the whole sum
                cost[i][j] = best
        return cost[0][n - 1]
