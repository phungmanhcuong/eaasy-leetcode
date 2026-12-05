class Solution:
    def countPoints(self, points: List[List[int]], queries: List[List[int]]) -> List[int]:
        return [
            sum((px - cx) ** 2 + (py - cy) ** 2 <= r * r for px, py in points)  # on the edge counts as inside
            for cx, cy, r in queries
        ]
