class Solution:
    def colorTheGrid(self, m: int, n: int) -> int:
        mod = 1_000_000_007
        # valid colourings of one column: no equal colours above each other
        cols = [c for c in product(range(3), repeat=m) if all(a != b for a, b in zip(c, c[1:]))]
        fits = [[all(x != y for x, y in zip(a, b)) for b in cols] for a in cols]  # side by side: no equal colours
        ways = [1] * len(cols)  # the first column
        for _ in range(n - 1):
            ways = [sum(ways[a] for a in range(len(cols)) if fits[a][b]) % mod for b in range(len(cols))]
        return sum(ways) % mod
