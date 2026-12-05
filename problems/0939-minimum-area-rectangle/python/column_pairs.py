class Solution:
    def minAreaRect(self, points: List[List[int]]) -> int:
        columns = defaultdict(list)  # x -> the y values in that column
        for x, y in points:
            columns[x].append(y)
        last_column = {}  # (y1, y2) -> the latest x whose column has both
        best = inf
        for x in sorted(columns):
            ys = sorted(columns[x])
            for i, y1 in enumerate(ys):
                for y2 in ys[i + 1 :]:
                    if (y1, y2) in last_column:
                        # the nearest earlier column gives the narrowest rectangle for this pair
                        best = min(best, (x - last_column[y1, y2]) * (y2 - y1))
                    last_column[y1, y2] = x
        return 0 if best == inf else best
