class Solution:
    def numSubmat(self, mat: List[List[int]]) -> int:
        n = len(mat[0])
        height = [0] * n  # ones going straight up from this row in each column
        total = 0
        for row in mat:
            height = [h + 1 if v else 0 for h, v in zip(height, row)]
            for c in range(n):  # rectangles whose bottom-right corner is (this row, c)
                lowest = inf
                for left in range(c, -1, -1):
                    if height[left] == 0:
                        break
                    lowest = min(lowest, height[left])
                    total += lowest  # columns left..c: one rectangle for each possible height 1..lowest
        return total
