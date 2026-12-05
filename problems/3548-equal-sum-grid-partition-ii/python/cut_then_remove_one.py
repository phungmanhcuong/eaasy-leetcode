class Solution:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        def horizontal(g) -> bool:
            m, n = len(g), len(g[0])
            total = sum(map(sum, g))
            below = Counter(v for row in g for v in row)  # values in the bottom part
            above = Counter()  # values in the top part
            top = 0

            def can_lose(r1: int, r2: int, d: int, counts) -> bool:
                """Can rows r1..r2 lose one cell worth d and stay in one piece?"""
                rows = r2 - r1 + 1
                if rows * n == 1:
                    return False  # the part would be empty
                if rows >= 2 and n >= 2:
                    return counts[d] > 0  # any cell may go
                if rows == 1:
                    return d in (g[r1][0], g[r1][-1])  # a single row: only an end cell
                return d in (g[r1][0], g[r2][0])  # a single column: only the top or bottom cell

            for i in range(m - 1):  # cut below row i
                for v in g[i]:
                    top += v
                    above[v] += 1
                    below[v] -= 1
                bottom = total - top
                if top == bottom:
                    return True
                if top > bottom and can_lose(0, i, top - bottom, above):
                    return True
                if bottom > top and can_lose(i + 1, m - 1, bottom - top, below):
                    return True
            return False

        return horizontal(grid) or horizontal([list(c) for c in zip(*grid)])  # vertical cuts, turned
