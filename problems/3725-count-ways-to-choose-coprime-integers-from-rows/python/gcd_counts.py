class Solution:
    def countCoprime(self, mat: List[List[int]]) -> int:
        mod = 10**9 + 7
        ways = {0: 1}  # gcd so far -> number of ways (0 = nothing chosen)
        for row in mat:
            row_count = Counter(row)
            nxt = defaultdict(int)
            for d, w in ways.items():
                for x, c in row_count.items():
                    nd = gcd(d, x)  # pick x from this row
                    nxt[nd] = (nxt[nd] + w * c) % mod
            ways = nxt
        return ways.get(1, 0)
