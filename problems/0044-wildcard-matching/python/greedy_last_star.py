class Solution:
    def isMatch(self, s: str, p: str) -> bool:
        i = j = 0  # positions in the text and in the pattern
        star = -1  # pattern index of the last star seen
        mark = 0  # text position up to which that star has been stretched
        while i < len(s):
            if j < len(p) and p[j] in ("?", s[i]):
                i += 1  # one character matches one character
                j += 1
            elif j < len(p) and p[j] == "*":
                star, mark = j, i  # remember the star; first try it as empty
                j += 1
            elif star != -1:
                mark += 1  # mismatch: let the last star take one more character and retry after it
                i, j = mark, star + 1
            else:
                return False  # mismatch and no star to fall back on
        while j < len(p) and p[j] == "*":
            j += 1  # the text is used up: only stars may remain
        return j == len(p)
