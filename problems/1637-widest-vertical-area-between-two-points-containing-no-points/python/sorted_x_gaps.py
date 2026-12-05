class Solution:
    def maxWidthOfVerticalArea(self, points: List[List[int]]) -> int:
        xs = sorted(x for x, _ in points)  # the height of a vertical strip does not matter
        return max(b - a for a, b in zip(xs, xs[1:]))
