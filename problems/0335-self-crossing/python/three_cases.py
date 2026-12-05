class Solution:
    def isSelfCrossing(self, distance: List[int]) -> bool:
        d = distance
        for i in range(3, len(d)):
            # 1. the segment crosses the one three moves back (the spiral turned inwards and came too far)
            if d[i] >= d[i - 2] and d[i - 1] <= d[i - 3]:
                return True
            # 2. the segment meets the one four moves back head-on (same line, they touch)
            if i >= 4 and d[i - 1] == d[i - 3] and d[i] + d[i - 4] >= d[i - 2]:
                return True
            # 3. the segment crosses the one five moves back (outward spiral that turned inwards)
            if (i >= 5 and d[i - 2] >= d[i - 4] and d[i - 1] <= d[i - 3]
                    and d[i] + d[i - 4] >= d[i - 2] and d[i - 1] + d[i - 5] >= d[i - 3]):
                return True
        return False
