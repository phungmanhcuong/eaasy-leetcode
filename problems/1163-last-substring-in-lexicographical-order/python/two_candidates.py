class Solution:
    def lastSubstring(self, s: str) -> str:
        n = len(s)
        i, j, k = 0, 1, 0  # best start, challenger, length of their common prefix
        while j + k < n:
            a, b = s[i + k], s[j + k]
            if a == b:
                k += 1
            elif a > b:
                j = j + k + 1  # no start in [j, j + k] can beat the corresponding start in [i, i + k]
                k = 0
            else:
                i = max(i + k + 1, j)  # the same argument for i; never fall behind the challenger
                j = i + 1
                k = 0
        return s[i:]
