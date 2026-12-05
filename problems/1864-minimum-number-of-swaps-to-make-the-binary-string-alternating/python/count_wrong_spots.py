class Solution:
    def minSwaps(self, s: str) -> int:
        n, ones = len(s), s.count("1")
        best = inf
        for first in (0, 1):  # the pattern starting with `first`
            need_ones = (n + 1) // 2 if first else n // 2
            if need_ones != ones:
                continue  # this pattern needs a different number of ones
            wrong = sum(int(c) != first ^ (i % 2) for i, c in enumerate(s))
            best = min(best, wrong // 2)  # one swap fixes a wrong 0 and a wrong 1
        return -1 if best == inf else best
