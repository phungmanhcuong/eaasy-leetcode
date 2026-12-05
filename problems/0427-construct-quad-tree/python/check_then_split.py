class Solution:
    def construct(self, grid: List[List[int]]) -> "Node":
        def build(r: int, c: int, size: int) -> "Node":
            first = grid[r][c]
            if all(grid[i][j] == first for i in range(r, r + size) for j in range(c, c + size)):
                return Node(first == 1, True)  # the whole square has one value
            half = size // 2
            return Node(
                True,
                False,
                build(r, c, half),
                build(r, c + half, half),
                build(r + half, c, half),
                build(r + half, c + half, half),
            )

        return build(0, 0, len(grid))
