class Solution:
    def rectangleArea(self, rectangles: List[List[int]]) -> int:
        events = []  # (x, +1 open / -1 close, y1, y2)
        for x1, y1, x2, y2 in rectangles:
            events.append((x1, 1, y1, y2))
            events.append((x2, -1, y1, y2))
        events.sort()

        def covered_length(intervals: List[Tuple[int, int]]) -> int:
            """Total length of the union of the intervals."""
            total = 0
            reach = -1  # everything below this y is already counted
            for lo, hi in sorted(intervals):
                lo = max(lo, reach)
                if hi > lo:
                    total += hi - lo
                    reach = hi
            return total

        active = []  # y-intervals of the rectangles cut by the sweep line
        area = 0
        prev_x = events[0][0]
        for x, kind, y1, y2 in events:
            area += covered_length(active) * (x - prev_x)  # the strip between prev_x and this event
            prev_x = x
            if kind == 1:
                active.append((y1, y2))
            else:
                active.remove((y1, y2))
        return area % 1_000_000_007
