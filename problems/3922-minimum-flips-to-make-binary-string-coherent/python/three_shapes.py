class Solution:
    def minFlips(self, s: str) -> int:
        n, ones = len(s), s.count("1")
        best = min(max(ones - 1, 0), n - ones)  # keep at most one 1, or make all 1s
        if n >= 2:  # 1, then only 0s, then 1
            middle_ones = s[1:-1].count("1")
            ends = (s[0] == "0") + (s[-1] == "0")
            best = min(best, ends + middle_ones)
        return best
