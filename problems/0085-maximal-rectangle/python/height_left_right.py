class Solution:
    def maximalRectangle(self, matrix: List[List[str]]) -> int:
        n = len(matrix[0])
        height = [0] * n  # ones straight up from this cell
        left = [0] * n  # the rectangle of that height can start here ...
        right = [n] * n  # ... and end just before here
        best = 0
        for row in matrix:
            cur_left = 0  # first column after the last 0 in this row
            for j in range(n):
                if row[j] == "1":
                    height[j] += 1
                    left[j] = max(left[j], cur_left)  # narrow to fit this row too
                else:
                    height[j] = 0
                    left[j] = 0  # no rectangle here: reset to the widest value
                    cur_left = j + 1
            cur_right = n  # the last 0 seen from the right
            for j in range(n - 1, -1, -1):
                if row[j] == "1":
                    right[j] = min(right[j], cur_right)
                else:
                    right[j] = n
                    cur_right = j
            for j in range(n):
                best = max(best, height[j] * (right[j] - left[j]))
        return best
