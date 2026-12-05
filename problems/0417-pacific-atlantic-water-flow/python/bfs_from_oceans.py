class Solution:
    def pacificAtlantic(self, heights: List[List[int]]) -> List[List[int]]:
        m, n = len(heights), len(heights[0])

        def flood(starts) -> set:
            """Multi-source search uphill from the given border cells."""
            reached = set(starts)
            queue = deque(reached)
            while queue:
                r, c = queue.popleft()
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if (0 <= nr < m and 0 <= nc < n and (nr, nc) not in reached
                            and heights[nr][nc] >= heights[r][c]):
                        reached.add((nr, nc))
                        queue.append((nr, nc))
            return reached

        pacific = flood([(r, 0) for r in range(m)] + [(0, c) for c in range(n)])
        atlantic = flood([(r, n - 1) for r in range(m)] + [(m - 1, c) for c in range(n)])
        return [list(cell) for cell in pacific & atlantic]
