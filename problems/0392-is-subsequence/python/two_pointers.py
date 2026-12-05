class Solution:
    def isSubsequence(self, s: str, t: str) -> bool:
        i = 0  # next character of s to match
        for c in t:
            if i < len(s) and s[i] == c:
                i += 1  # matched at the earliest possible place
        return i == len(s)
