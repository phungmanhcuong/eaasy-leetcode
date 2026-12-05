class Solution:
    def validSquare(self, p1: List[int], p2: List[int], p3: List[int], p4: List[int]) -> bool:
        pts = [p1, p2, p3, p4]
        d = sorted(
            (pts[i][0] - pts[j][0]) ** 2 + (pts[i][1] - pts[j][1]) ** 2  # squared distances between all pairs
            for i in range(4)
            for j in range(i + 1, 4)
        )
        # four equal sides (not zero), then two equal diagonals
        return 0 < d[0] == d[1] == d[2] == d[3] and d[4] == d[5]
