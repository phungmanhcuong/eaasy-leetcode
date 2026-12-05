class Solution:
    def minimumDistance(self, points: List[List[int]]) -> int:
        n = len(points)
        s = [x + y for x, y in points]
        d = [x - y for x, y in points]
        cand = {max(range(n), key=s.__getitem__), min(range(n), key=s.__getitem__),
                max(range(n), key=d.__getitem__), min(range(n), key=d.__getitem__)}  # the extreme points

        def widest(skip: int) -> int:
            """Largest Manhattan distance among all points except one."""
            ss = [s[i] for i in range(n) if i != skip]
            dd = [d[i] for i in range(n) if i != skip]
            return max(max(ss) - min(ss), max(dd) - min(dd))

        return min(widest(i) for i in cand)
