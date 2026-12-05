class Solution:
    def findMismatchedSegments(self, s1: str, s2: str) -> List[List[str]]:
        res, start = [], -1  # start of the current differing run
        for i in range(len(s1) + 1):
            differs = i < len(s1) and s1[i] != s2[i]
            if differs and start < 0:
                start = i
            elif not differs and start >= 0:
                res.append([s1[start:i], s2[start:i]])  # the run just ended
                start = -1
        return res
