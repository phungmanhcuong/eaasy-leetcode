class Solution:
    def isMatch(self, s: str, p: str) -> bool:
        @cache
        def match(i: int, j: int) -> bool:
            """Does s[i:] match p[j:]?"""
            if j == len(p):
                return i == len(s)
            first = i < len(s) and p[j] in (".", s[i])
            if j + 1 < len(p) and p[j + 1] == "*":
                return match(i, j + 2) or (first and match(i + 1, j))  # skip "x*", or let it take one character
            return first and match(i + 1, j + 1)

        return match(0, 0)
