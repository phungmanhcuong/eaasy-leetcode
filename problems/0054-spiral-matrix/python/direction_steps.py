class Solution:
    def spiralOrder(self, matrix: List[List[int]]) -> List[int]:
        dirs = [(0, 1), (1, 0), (0, -1), (-1, 0)]  # right, down, left, up
        # cells still to walk horizontally and vertically; the walk starts just left of the grid
        steps = [len(matrix[0]), len(matrix) - 1]
        res = []
        r, c, d = 0, -1, 0
        while steps[d % 2] > 0:
            for _ in range(steps[d % 2]):
                r += dirs[d][0]
                c += dirs[d][1]
                res.append(matrix[r][c])
            steps[d % 2] -= 1  # the next run in this orientation is one shorter
            d = (d + 1) % 4  # turn right
        return res
