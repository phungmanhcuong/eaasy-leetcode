class Solution:
    def countLocalMaximums(self, matrix: List[List[int]]) -> int:
        n, m = len(matrix), len(matrix[0])
        lg = [0] * (max(n, m) + 1)
        for i in range(2, len(lg)):
            lg[i] = lg[i // 2] + 1
        la, lb = lg[n] + 1, lg[m] + 1
        st = [[None] * lb for _ in range(la)]  # st[a][b][i][j] = max of a 2^a x 2^b block starting at (i, j)
        st[0][0] = [row[:] for row in matrix]
        for b in range(1, lb):
            prev, h = st[0][b - 1], 1 << (b - 1)
            st[0][b] = [[max(row[j], row[j + h]) for j in range(m - (1 << b) + 1)] for row in prev]
        for a in range(1, la):
            h = 1 << (a - 1)
            for b in range(lb):
                prev = st[a - 1][b]
                st[a][b] = [[max(x, y) for x, y in zip(prev[i], prev[i + h])] for i in range(n - (1 << a) + 1)]

        def query(r1: int, r2: int, c1: int, c2: int) -> int:  # max over the rectangle, clipped; -1 if empty
            r1, c1, r2, c2 = max(r1, 0), max(c1, 0), min(r2, n - 1), min(c2, m - 1)
            if r1 > r2 or c1 > c2:
                return -1
            a, b = lg[r2 - r1 + 1], lg[c2 - c1 + 1]
            t = st[a][b]
            r3, c3 = r2 - (1 << a) + 1, c2 - (1 << b) + 1
            return max(t[r1][c1], t[r3][c1], t[r1][c3], t[r3][c3])

        count = 0
        for r in range(n):
            for c in range(m):
                x = matrix[r][c]
                if x == 0:
                    continue
                # the square of radius x without its corners = two overlapping rectangles
                big = max(query(r - x, r + x, c - x + 1, c + x - 1), query(r - x + 1, r + x - 1, c - x, c + x))
                count += big <= x
        return count
