class Solution:
    def maxRectangleArea(self, xCoord: List[int], yCoord: List[int]) -> int:
        ys = sorted(set(yCoord))  # y ranks for the Fenwick tree
        size = len(ys)
        tree = [0] * (size + 1)

        def add(y: int) -> None:
            i = bisect_left(ys, y) + 1
            while i <= size:
                tree[i] += 1
                i += i & -i

        def prefix(i: int) -> int:
            s = 0
            while i:
                s += tree[i]
                i -= i & -i
            return s

        def count_in(y1: int, y2: int) -> int:
            """Points added so far with y in [y1, y2]."""
            return prefix(bisect_right(ys, y2)) - prefix(bisect_left(ys, y1))

        columns = defaultdict(list)
        for x, y in zip(xCoord, yCoord):
            columns[x].append(y)
        seen = {}  # (y1, y2) -> (column x, points in [y1, y2] up to that column)
        best = -1
        for x in sorted(columns):
            col = sorted(columns[x])
            pairs = list(zip(col, col[1:]))  # neighbouring points in this column
            for y1, y2 in pairs:
                if (y1, y2) in seen:
                    left_x, before = seen[(y1, y2)]
                    if count_in(y1, y2) == before:  # nothing new in [y1, y2] since then
                        best = max(best, (x - left_x) * (y2 - y1))
            for y in col:
                add(y)
            for y1, y2 in pairs:  # remember this column for later columns
                seen[(y1, y2)] = (x, count_in(y1, y2))
        return best
