class Solution:
    def findMinArrowShots(self, points: List[List[int]]) -> int:
        balloons = sorted(points)
        arrows = 1
        common_end = balloons[0][1]  # right end of the part shared by all balloons of the current group
        for start, end in balloons[1:]:
            if start <= common_end:
                common_end = min(common_end, end)  # joins the group; the shared part may shrink
            else:
                arrows += 1  # nothing in common any more: a new group
                common_end = end
        return arrows
