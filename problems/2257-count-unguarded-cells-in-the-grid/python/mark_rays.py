class Solution:
    def countUnguarded(self, m: int, n: int, guards: List[List[int]], walls: List[List[int]]) -> int:
        cell = [[0] * n for _ in range(m)]  # 0 free, 1 seen, 2 guard, 3 wall
        for r, c in guards:
            cell[r][c] = 2
        for r, c in walls:
            cell[r][c] = 3
        for gr, gc in guards:
            for dr, dc in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                r, c = gr + dr, gc + dc
                while 0 <= r < m and 0 <= c < n and cell[r][c] < 2:  # guards and walls block the view
                    cell[r][c] = 1
                    r, c = r + dr, c + dc
        return sum(row.count(0) for row in cell)
