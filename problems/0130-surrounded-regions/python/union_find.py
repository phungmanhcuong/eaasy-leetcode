class Solution:
    def solve(self, board: List[List[str]]) -> None:
        m, n = len(board), len(board[0])
        outside = m * n  # one extra node that stands for "connected to the border"
        parent = list(range(m * n + 1))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]  # path halving
                x = parent[x]
            return x

        for r in range(m):
            for c in range(n):
                if board[r][c] != "O":
                    continue
                cell = r * n + c
                if r in (0, m - 1) or c in (0, n - 1):
                    parent[find(cell)] = find(outside)
                if r + 1 < m and board[r + 1][c] == "O":
                    parent[find(cell)] = find(cell + n)  # the cell below
                if c + 1 < n and board[r][c + 1] == "O":
                    parent[find(cell)] = find(cell + 1)  # the cell to the right
        for r in range(m):
            for c in range(n):
                if board[r][c] == "O" and find(r * n + c) != find(outside):
                    board[r][c] = "X"
