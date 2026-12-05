class Solution:
    def latestDayToCross(self, row: int, col: int, cells: List[List[int]]) -> int:
        def can_cross(day: int) -> bool:
            water = {(r - 1, c - 1) for r, c in cells[:day]}  # flooded by the end of `day`
            queue = deque((0, c) for c in range(col) if (0, c) not in water)  # start on the top row
            seen = set(queue)
            while queue:
                r, c = queue.popleft()
                if r == row - 1:
                    return True  # reached the bottom row
                for y, x in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= y < row and 0 <= x < col and (y, x) not in water and (y, x) not in seen:
                        seen.add((y, x))
                        queue.append((y, x))
            return False

        lo, hi = 0, len(cells)  # the last day on which crossing still works
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if can_cross(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo
