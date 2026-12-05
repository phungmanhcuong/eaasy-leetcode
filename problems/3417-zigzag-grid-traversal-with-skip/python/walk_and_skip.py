class Solution:
    def zigzagTraversal(self, grid: List[List[int]]) -> List[int]:
        walk = []
        for i, row in enumerate(grid):
            walk.extend(row if i % 2 == 0 else reversed(row))  # odd rows go right to left
        return walk[::2]  # keep every second cell
