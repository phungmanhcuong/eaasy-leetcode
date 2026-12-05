class Solution:
    def largestTriangleArea(self, points: List[List[int]]) -> float:
        best = 0  # twice the largest area, as an integer
        for (x1, y1), (x2, y2), (x3, y3) in combinations(points, 3):
            # cross product of the edges 1->2 and 1->3: twice the signed area
            cross = (x2 - x1) * (y3 - y1) - (x3 - x1) * (y2 - y1)
            best = max(best, abs(cross))
        return best / 2
