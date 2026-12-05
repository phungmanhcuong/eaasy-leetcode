class Solution:
    def minRectanglesToCoverPoints(self, points: List[List[int]], w: int) -> int:
        count, covered_to = 0, -inf
        for x in sorted(p[0] for p in points):  # only x matters: rectangles can be as tall as needed
            if x > covered_to:
                count += 1  # start a new rectangle at this point
                covered_to = x + w
        return count
