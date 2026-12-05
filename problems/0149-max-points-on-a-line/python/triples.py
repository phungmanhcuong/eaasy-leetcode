class Solution:
    def maxPoints(self, points: List[List[int]]) -> int:
        n = len(points)
        best = min(n, 2)
        for i in range(n):
            xi, yi = points[i]
            for j in range(i + 1, n):
                dx, dy = points[j][0] - xi, points[j][1] - yi
                # k lies on the line through i and j when the cross product of the two directions is 0
                count = 2 + sum(
                    1 for k in range(j + 1, n) if dx * (points[k][1] - yi) == dy * (points[k][0] - xi)
                )
                best = max(best, count)
        return best
