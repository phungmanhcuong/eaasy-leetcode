class Solution:
    def minFlips(self, s: str) -> int:
        n = len(s)
        t = s + s  # every rotation is a window of length n in here
        diff = 0  # mismatches against 0101... inside the window
        best = inf
        for i in range(2 * n):
            diff += int(t[i]) != i % 2
            if i >= n:
                diff -= int(t[i - n]) != (i - n) % 2  # that character left the window
            if i >= n - 1:
                best = min(best, diff, n - diff)  # n - diff: against 1010...
        return best
