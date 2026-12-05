class Solution:
    def splitPainting(self, segments: List[List[int]]) -> List[List[int]]:
        change = defaultdict(int)  # point -> change in the colour sum there
        for start, end, color in segments:
            change[start] += color
            change[end] -= color
        res = []
        total = 0
        points = sorted(change)
        for a, b in zip(points, points[1:]):
            # every start or end is a boundary, even when the sum does not change there (the mix changes)
            total += change[a]
            if total:
                res.append([a, b, total])
        return res
