class Solution:
    def minFlips(self, mat: List[List[int]]) -> int:
        m, n = len(mat), len(mat[0])
        cells = m * n
        start = sum(1 << (r * n + c) for r in range(m) for c in range(n) if mat[r][c])
        effect = []  # bits flipped by pressing each cell
        for r in range(m):
            for c in range(n):
                bits = 0
                for nr, nc in ((r, c), (r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < m and 0 <= nc < n:
                        bits |= 1 << (nr * n + nc)
                effect.append(bits)
        best = -1
        for presses in range(1 << cells):  # each cell pressed once or not at all
            state = start
            for i in range(cells):
                if presses >> i & 1:
                    state ^= effect[i]
            if state == 0:
                count = bin(presses).count("1")
                if best < 0 or count < best:
                    best = count
        return best
