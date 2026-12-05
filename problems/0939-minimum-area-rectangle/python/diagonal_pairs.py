class Solution:
    def minAreaRect(self, points: List[List[int]]) -> int:
        present = {(x, y) for x, y in points}
        best = inf
        for i, (x1, y1) in enumerate(points):
            for x2, y2 in points[:i]:
                if x1 == x2 or y1 == y2:
                    continue  # not a diagonal of an axis-parallel rectangle with positive area
                if (x1, y2) in present and (x2, y1) in present:
                    best = min(best, abs(x1 - x2) * abs(y1 - y2))
        return 0 if best == inf else best
