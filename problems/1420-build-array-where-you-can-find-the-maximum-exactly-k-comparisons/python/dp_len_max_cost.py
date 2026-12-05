class Solution:
    def numOfArrays(self, n: int, m: int, k: int) -> int:
        mod = 1_000_000_007
        if k == 0:
            return 0
        # ways[mx][c]: arrays so far with maximum mx and cost c
        ways = [[0] * (k + 1) for _ in range(m + 1)]
        for mx in range(1, m + 1):
            ways[mx][1] = 1  # the first number is always a new maximum
        for _ in range(n - 1):
            nxt = [[0] * (k + 1) for _ in range(m + 1)]
            for c in range(1, k + 1):
                smaller_max_sum = 0  # sum of ways[j][c - 1] for j < mx
                for mx in range(1, m + 1):
                    # stay: the new number is at most mx; new max: it is mx and beats an older maximum j < mx
                    nxt[mx][c] = (ways[mx][c] * mx + smaller_max_sum) % mod
                    smaller_max_sum = (smaller_max_sum + ways[mx][c - 1]) % mod
            ways = nxt
        return sum(ways[mx][k] for mx in range(1, m + 1)) % mod
