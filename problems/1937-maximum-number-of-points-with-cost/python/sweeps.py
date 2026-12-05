class Solution:
    def maxPoints(self, points: List[List[int]]) -> int:
        prev = points[0][:]
        n = len(prev)
        for row in points[1:]:
            left = prev[:]  # best prev[j] - (c - j) for j <= c
            for c in range(1, n):
                left[c] = max(left[c], left[c - 1] - 1)  # moving one column further costs 1 more
            right = prev[:]  # best prev[j] - (j - c) for j >= c
            for c in range(n - 2, -1, -1):
                right[c] = max(right[c], right[c + 1] - 1)
            prev = [row[c] + max(left[c], right[c]) for c in range(n)]
        return max(prev)
