class Solution:
    def findMinArrowShots(self, points: List[List[int]]) -> int:
        arrows = 0
        arrow_at = -inf  # position of the last arrow
        for start, end in sorted(points, key=lambda b: b[1]):
            if start > arrow_at:  # the last arrow misses this balloon
                arrows += 1
                arrow_at = end  # shoot as far right as this balloon allows
        return arrows
