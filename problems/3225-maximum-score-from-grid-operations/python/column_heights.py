class Solution:
    def maximumScore(self, grid: List[List[int]]) -> int:
        n = len(grid)
        if n == 1:
            return 0
        pre = [[0] * (n + 1) for _ in range(n)]  # pre[j][t]: sum of column j, rows 0..t-1
        for j in range(n):
            for i in range(n):
                pre[j][i + 1] = pre[j][i] + grid[i][j]

        def white(j: int, h: int, t: int) -> int:
            """Score of column j's white cells (height h) when a neighbour reaches down to t."""
            return pre[j][t] - pre[j][h] if t > h else 0

        none = -inf
        # best[a][b]: columns before j fully scored; column j-1 has height a, column j height b
        best = [[0 if a == 0 else none for _ in range(n + 1)] for a in range(n + 1)]
        for j in range(n - 1):
            nxt = [[none] * (n + 1) for _ in range(n + 1)]
            for b in range(n + 1):
                up_to = list(accumulate((best[a][b] for a in range(n + 1)), max))  # max over a <= c
                above = [none] * (n + 2)  # max over a > c of best[a][b] + white(j, b, a)
                for a in range(n, 0, -1):
                    v = best[a][b] + white(j, b, a) if best[a][b] != none else none
                    above[a - 1] = max(above[a], v)
                for c in range(n + 1):  # c: height of column j + 1
                    left = up_to[c] + white(j, b, c) if up_to[c] != none else none  # neighbours reach c
                    nxt[b][c] = max(left, above[c])
            best = nxt
        return max(best[a][b] + white(n - 1, b, a)
                   for a in range(n + 1) for b in range(n + 1) if best[a][b] != none)  # last column
