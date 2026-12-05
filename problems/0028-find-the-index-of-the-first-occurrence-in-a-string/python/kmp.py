class Solution:
    def strStr(self, haystack: str, needle: str) -> int:
        m = len(needle)
        # fail[i]: length of the longest proper prefix of needle[:i+1] that is also its suffix
        fail = [0] * m
        k = 0
        for i in range(1, m):
            while k and needle[i] != needle[k]:
                k = fail[k - 1]
            if needle[i] == needle[k]:
                k += 1
            fail[i] = k
        # k = number of needle characters matched so far; the haystack index never goes back
        k = 0
        for i, c in enumerate(haystack):
            while k and c != needle[k]:
                k = fail[k - 1]  # fall back to the next shorter prefix that still fits
            if c == needle[k]:
                k += 1
            if k == m:
                return i - m + 1
        return -1
