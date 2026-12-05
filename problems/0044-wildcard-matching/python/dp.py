class Solution:
    def isMatch(self, s: str, p: str) -> bool:
        n = len(p)
        # ok[j]: the text read so far matches the first j pattern characters (one row of the full table)
        ok = [False] * (n + 1)
        ok[0] = True
        for j in range(1, n + 1):
            if p[j - 1] != "*":
                break
            ok[j] = True  # leading stars match the empty text
        for c in s:
            diagonal = ok[0]  # the value of (i - 1, j - 1)
            ok[0] = False  # a non-empty text never matches the empty pattern
            for j in range(1, n + 1):
                above = ok[j]  # the value of (i - 1, j)
                if p[j - 1] == "*":
                    ok[j] = above or ok[j - 1]  # the star takes c, or the star is empty
                else:
                    ok[j] = diagonal and p[j - 1] in ("?", c)
                diagonal = above
        return ok[n]
