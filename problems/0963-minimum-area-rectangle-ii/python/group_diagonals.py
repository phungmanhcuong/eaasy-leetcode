class Solution:
    def minAreaFreeRect(self, points: List[List[int]]) -> float:
        # key: doubled midpoint and squared length of a segment -> the segments (as pairs of points)
        groups = defaultdict(list)
        for i, (x1, y1) in enumerate(points):
            for x2, y2 in points[:i]:
                key = (x1 + x2, y1 + y2, (x1 - x2) ** 2 + (y1 - y2) ** 2)
                groups[key].append(((x1, y1), (x2, y2)))
        best = inf
        for segments in groups.values():
            for a, (p1, _) in enumerate(segments):
                for p3, p4 in segments[:a]:
                    # diagonals p1-p2 and p3-p4: the sides at corner p1 lead to p3 and p4
                    area = math.dist(p1, p3) * math.dist(p1, p4)
                    best = min(best, area)
        return 0.0 if best == inf else best
