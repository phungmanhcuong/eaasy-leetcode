class Solution:
    def nearestValidPoint(self, x: int, y: int, points: List[List[int]]) -> int:
        best, best_dist = -1, inf
        for i, (px, py) in enumerate(points):
            if px == x or py == y:  # valid: same x or same y
                d = abs(px - x) + abs(py - y)
                if d < best_dist:  # strictly smaller keeps the lowest index on ties
                    best, best_dist = i, d
        return best
