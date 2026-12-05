class Solution:
    def captureForts(self, forts: List[int]) -> int:
        best, last = 0, -1  # last: index of the last non-empty position
        for i, f in enumerate(forts):
            if f:
                if last >= 0 and forts[last] == -f:  # one is ours (1), the other the target (-1)
                    best = max(best, i - last - 1)  # everything between is an enemy fort (0)
                last = i
        return best
