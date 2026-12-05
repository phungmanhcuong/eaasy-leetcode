class Solution:
    def outerTrees(self, trees: List[List[int]]) -> List[List[int]]:
        def cross(o, a, b) -> int:
            """> 0: o -> a -> b turns left (counter-clockwise); < 0: right; 0: the three points are collinear."""
            return (a[0] - o[0]) * (b[1] - o[1]) - (a[1] - o[1]) * (b[0] - o[0])

        pts = sorted(map(tuple, trees))
        if len(pts) <= 3:
            return [list(p) for p in pts]  # one, two or three points are all on their own hull

        def half_hull(points) -> list:
            hull = []
            for p in points:
                while len(hull) >= 2 and cross(hull[-2], hull[-1], p) < 0:
                    hull.pop()  # a clockwise turn: the middle point is inside
                hull.append(p)
            return hull

        lower = half_hull(pts)  # left to right
        upper = half_hull(reversed(pts))  # right to left
        # the end points (and everything, if all points are collinear) appear in both halves: a set removes them
        return [list(p) for p in set(lower + upper)]
