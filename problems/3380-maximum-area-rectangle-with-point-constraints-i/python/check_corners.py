class Solution:
    def maxRectangleArea(self, points: List[List[int]]) -> int:
        have = {tuple(p) for p in points}
        best = -1
        for ax, ay in points:
            for bx, by in points:
                if ax >= bx or ay >= by:
                    continue  # (ax, ay) is the bottom-left, (bx, by) the top-right corner
                if (ax, by) not in have or (bx, ay) not in have:
                    continue  # the other two corners are missing
                inside = sum(1 for x, y in points if ax <= x <= bx and ay <= y <= by)
                if inside == 4:  # only the four corners
                    best = max(best, (bx - ax) * (by - ay))
        return best
