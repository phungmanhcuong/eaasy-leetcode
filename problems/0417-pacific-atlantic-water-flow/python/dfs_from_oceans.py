class Solution:
    def pacificAtlantic(self, heights: List[List[int]]) -> List[List[int]]:
        m, n = len(heights), len(heights[0])

        def climb(r: int, c: int, reached: set) -> None:
            """Marks every cell from which water can flow down to (r, c): walk to equal or higher neighbours."""
            reached.add((r, c))
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if (0 <= nr < m and 0 <= nc < n and (nr, nc) not in reached
                        and heights[nr][nc] >= heights[r][c]):
                    climb(nr, nc, reached)

        pacific, atlantic = set(), set()  # cells from which water can reach each ocean
        for r in range(m):
            if (r, 0) not in pacific:
                climb(r, 0, pacific)  # left edge
            if (r, n - 1) not in atlantic:
                climb(r, n - 1, atlantic)  # right edge
        for c in range(n):
            if (0, c) not in pacific:
                climb(0, c, pacific)  # top edge
            if (m - 1, c) not in atlantic:
                climb(m - 1, c, atlantic)  # bottom edge
        return [list(cell) for cell in pacific & atlantic]
