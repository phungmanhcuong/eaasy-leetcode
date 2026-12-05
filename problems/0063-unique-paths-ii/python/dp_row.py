class Solution:
    def uniquePathsWithObstacles(self, obstacleGrid: List[List[int]]) -> int:
        n = len(obstacleGrid[0])
        ways = [0] * n  # ways[c]: paths to column c of the current row
        ways[0] = 1  # one way to stand on the start (cleared below if it is blocked)
        for row in obstacleGrid:
            for c in range(n):
                if row[c] == 1:
                    ways[c] = 0  # no path ends on an obstacle
                elif c > 0:
                    ways[c] += ways[c - 1]  # from above (old value) + from the left
        return ways[n - 1]
