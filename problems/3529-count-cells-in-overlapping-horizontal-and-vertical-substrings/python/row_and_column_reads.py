class Solution:
    def countCells(self, grid: List[List[str]], pattern: str) -> int:
        m, n = len(grid), len(grid[0])

        def covered(text: str) -> List[bool]:
            """Positions of text covered by at least one match of pattern (KMP + difference array)."""
            p = pattern
            fail = [0] * len(p)
            k = 0
            for i in range(1, len(p)):
                while k and p[i] != p[k]:
                    k = fail[k - 1]
                if p[i] == p[k]:
                    k += 1
                fail[i] = k
            diff = [0] * (len(text) + 1)
            k = 0
            for i, ch in enumerate(text):
                while k and ch != p[k]:
                    k = fail[k - 1]
                if ch == p[k]:
                    k += 1
                if k == len(p):
                    diff[i - k + 1] += 1  # a match covers i - len + 1 .. i
                    diff[i + 1] -= 1
                    k = fail[k - 1]
            run, res = 0, []
            for d in diff[:-1]:
                run += d
                res.append(run > 0)
            return res

        in_row = covered("".join(grid[i][j] for i in range(m) for j in range(n)))  # row by row
        in_col = covered("".join(grid[i][j] for j in range(n) for i in range(m)))  # column by column
        return sum(1 for i in range(m) for j in range(n) if in_row[i * n + j] and in_col[j * m + i])
