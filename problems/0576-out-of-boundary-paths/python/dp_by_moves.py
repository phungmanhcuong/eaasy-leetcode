class Solution:
    def findPaths(self, m: int, n: int, maxMove: int, startRow: int, startColumn: int) -> int:
        mod = 1_000_000_007
        ways = {(startRow, startColumn): 1}  # cell -> paths of the current length that are there, still inside
        out = 0
        for _ in range(maxMove):
            nxt = defaultdict(int)
            for (r, c), w in ways.items():
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < m and 0 <= nc < n:
                        nxt[(nr, nc)] = (nxt[(nr, nc)] + w) % mod
                    else:
                        out += w  # this step leaves the grid: the path is complete
            out %= mod
            ways = nxt
        return out
