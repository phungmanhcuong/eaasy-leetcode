class Solution:
    def minSelection(self, availableIntervals: List[List[int]], targetIntervals: List[List[int]]) -> int:
        parts = []  # targets merged when they overlap or touch
        for a, b in sorted(targetIntervals):
            if parts and a <= parts[-1][1]:
                parts[-1][1] = max(parts[-1][1], b)
            else:
                parts.append([a, b])
        avail = sorted(availableIntervals)
        p, reach, covered, count = 0, -inf, -inf, 0  # reach: furthest end among intervals starting early enough
        for a, b in parts:
            while covered < b:
                fresh = covered < a  # the first uncovered point is a itself
                limit = a if fresh else covered
                while p < len(avail) and avail[p][0] <= limit:
                    reach = max(reach, avail[p][1])
                    p += 1
                if (reach < a) if fresh else (reach <= covered):
                    return -1  # nothing covers the next point
                count += 1
                covered = reach
        return count
